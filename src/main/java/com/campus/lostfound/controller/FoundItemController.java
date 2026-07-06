/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:39:49
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:39:52
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\controller\FoundItemController.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
package com.campus.lostfound.controller;

import com.campus.lostfound.common.PageResult;
import com.campus.lostfound.common.Result;
import com.campus.lostfound.dto.FoundItemPublishDTO;
import com.campus.lostfound.service.FoundItemService;
import com.campus.lostfound.vo.FoundItemVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.util.Map;

@RestController
@RequestMapping("/api/found-item")
public class FoundItemController {

    @Autowired
    private FoundItemService foundItemService;

    @PostMapping
    public Result<FoundItemVO> publish(HttpServletRequest request, @Valid @RequestBody FoundItemPublishDTO dto) {
        Long userId = (Long) request.getAttribute("userId");
        FoundItemVO vo = foundItemService.publish(userId, dto);
        return Result.success("发布成功，等待管理员审核", vo);
    }

    @GetMapping("/{id}")
    public Result<FoundItemVO> detail(@PathVariable Long id) {
        return Result.success(foundItemService.getDetail(id));
    }

    @GetMapping("/page")
    public Result<PageResult<FoundItemVO>> page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer categoryId,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            @RequestParam(required = false) Integer status) {
        return Result.success(foundItemService.queryPage(keyword, categoryId, startDate, endDate, status, null, page, pageSize));
    }

    @GetMapping("/my")
    public Result<PageResult<FoundItemVO>> myItems(HttpServletRequest request,
                                                    @RequestParam(defaultValue = "1") int page,
                                                    @RequestParam(defaultValue = "10") int pageSize,
                                                    @RequestParam(required = false) Integer status) {
        Long userId = (Long) request.getAttribute("userId");
        return Result.success(foundItemService.queryPage(null, null, null, null, status, userId, page, pageSize));
    }

    @PutMapping("/{id}/status")
    public Result<Void> updateStatus(@PathVariable Long id, @RequestBody Map<String, Integer> body) {
        foundItemService.updateStatus(id, body.get("status"));
        return Result.success();
    }

    @PutMapping("/{id}")
    public Result<FoundItemVO> update(HttpServletRequest request, @PathVariable Long id,
                                       @Valid @RequestBody FoundItemPublishDTO dto) {
        Long userId = (Long) request.getAttribute("userId");
        return Result.success(foundItemService.updateItem(id, userId, dto));
    }
}