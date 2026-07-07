package com.campus.lostfound.controller.admin;

import com.campus.lostfound.common.BusinessException;
import com.campus.lostfound.common.PageResult;
import com.campus.lostfound.common.Result;
import com.campus.lostfound.common.ResultCode;
import com.campus.lostfound.entity.AuditLog;
import com.campus.lostfound.entity.LostItem;
import com.campus.lostfound.entity.FoundItem;
import com.campus.lostfound.mapper.AuditLogMapper;
import com.campus.lostfound.mapper.LostItemMapper;
import com.campus.lostfound.mapper.FoundItemMapper;
import com.campus.lostfound.service.admin.AuditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/api/admin/audit")
public class AuditController {

    @Autowired
    private AuditService auditService;
    @Autowired
    private LostItemMapper lostItemMapper;
    @Autowired
    private FoundItemMapper foundItemMapper;
    @Autowired
    private AuditLogMapper auditLogMapper;

    /**
     * 获取待审核失物列表
     */
    @GetMapping("/lost")
    public Result<?> getPendingLostItems(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize) {
        int offset = (page - 1) * pageSize;
        List<LostItem> records = lostItemMapper.selectByPage(
                null, null, null, null, 0, null, offset, pageSize);
        long total = lostItemMapper.countByCondition(null, null, null, null, 0, null);
        PageResult<LostItem> pageResult = new PageResult<>(records, total, page, pageSize);
        return Result.success(pageResult);
    }

    /**
     * 获取待审核招领列表
     */
    @GetMapping("/found")
    public Result<?> getPendingFoundItems(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize) {
        int offset = (page - 1) * pageSize;
        List<FoundItem> records = foundItemMapper.selectByPage(
                null, null, null, null, 0, null, offset, pageSize);
        long total = foundItemMapper.countByCondition(null, null, null, null, 0, null);
        PageResult<FoundItem> pageResult = new PageResult<>(records, total, page, pageSize);
        return Result.success(pageResult);
    }

    /**
     * 审核失物
     */
    @PutMapping("/lost/{id}")
    public Result<?> auditLostItem(
            @PathVariable Long id,
            @RequestBody AuditRequest auditRequest,
            HttpServletRequest request) {
        Long adminId = (Long) request.getAttribute("adminId");
        if (auditRequest.getAction() == null) {
            throw new BusinessException(ResultCode.AUDIT_ACTION_INVALID);
        }
        auditService.auditLost(adminId, id, auditRequest.getAction(), auditRequest.getReason());
        return Result.success("审核操作成功");
    }

    /**
     * 审核招领
     */
    @PutMapping("/found/{id}")
    public Result<?> auditFoundItem(
            @PathVariable Long id,
            @RequestBody AuditRequest auditRequest,
            HttpServletRequest request) {
        Long adminId = (Long) request.getAttribute("adminId");
        if (auditRequest.getAction() == null) {
            throw new BusinessException(ResultCode.AUDIT_ACTION_INVALID);
        }
        auditService.auditFound(adminId, id, auditRequest.getAction(), auditRequest.getReason());
        return Result.success("审核操作成功");
    }

    /**
     * 查看审核日志
     */
    @GetMapping("/log")
    public Result<?> getAuditLog(
            HttpServletRequest request,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "20") int pageSize) {
        Long adminId = (Long) request.getAttribute("adminId");
        int offset = (page - 1) * pageSize;
        List<AuditLog> records = auditLogMapper.selectByAdmin(adminId, offset, pageSize);
        long total = auditLogMapper.countByAdmin(adminId);
        PageResult<AuditLog> pageResult = new PageResult<>(records, total, page, pageSize);
        return Result.success(pageResult);
    }

    public static class AuditRequest {
        private Integer action;
        private String reason;

        public Integer getAction() { return action; }
        public void setAction(Integer action) { this.action = action; }
        public String getReason() { return reason; }
        public void setReason(String reason) { this.reason = reason; }
    }
}