package com.campus.lostfound.controller.admin;

import com.campus.lostfound.common.BusinessException;
import com.campus.lostfound.common.PageResult;
import com.campus.lostfound.common.Result;
import com.campus.lostfound.common.ResultCode;
import com.campus.lostfound.entity.User;
import com.campus.lostfound.mapper.UserMapper;
import com.campus.lostfound.mapper.LostItemMapper;
import com.campus.lostfound.mapper.FoundItemMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/users")
public class AdminUserController {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private LostItemMapper lostItemMapper;
    @Autowired
    private FoundItemMapper foundItemMapper;

    /**
     * 获取用户列表（分页，支持搜索）
     */
    @GetMapping
    public Result<?> getUsers(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer status) {
        int offset = (page - 1) * pageSize;
        List<User> records = userMapper.selectByPage(keyword, status, offset, pageSize);
        long total = userMapper.countByCondition(keyword, status);
        PageResult<User> pageResult = new PageResult<>(records, total, page, pageSize);
        return Result.success(pageResult);
    }

    /**
     * 查看用户详情及发布的物品统计
     */
    @GetMapping("/{id}")
    public Result<?> getUserDetail(@PathVariable Long id) {
        User user = userMapper.selectById(id);
        if (user == null) {
            throw new BusinessException(ResultCode.NOT_FOUND);
        }

        Map<String, Object> detail = new HashMap<>();
        detail.put("user", user);
        detail.put("lostCount", lostItemMapper.countByCondition(null, null, null, null, null, id));
        detail.put("foundCount", foundItemMapper.countByCondition(null, null, null, null, null, id));
        return Result.success(detail);
    }

    /**
     * 启用/禁用用户
     */
    @PutMapping("/{id}/status")
    @Transactional
    public Result<?> updateUserStatus(
            @PathVariable Long id,
            @RequestBody StatusRequest statusRequest) {
        User user = userMapper.selectById(id);
        if (user == null) {
            throw new BusinessException(ResultCode.NOT_FOUND);
        }
        if (statusRequest.getStatus() == null ||
                (statusRequest.getStatus() != 0 && statusRequest.getStatus() != 1)) {
            throw new BusinessException(ResultCode.BAD_REQUEST);
        }
        userMapper.updateStatus(id, statusRequest.getStatus());
        return Result.success("用户状态更新成功");
    }

    public static class StatusRequest {
        private Integer status;

        public Integer getStatus() { return status; }
        public void setStatus(Integer status) { this.status = status; }
    }
}