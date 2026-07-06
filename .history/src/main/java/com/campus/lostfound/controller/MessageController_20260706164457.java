package com.campus.lostfound.controller;

import com.campus.lostfound.common.PageResult;
import com.campus.lostfound.common.Result;
import com.campus.lostfound.service.MessageService;
import com.campus.lostfound.vo.MessageVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;

@RestController
@RequestMapping("/api/message")
public class MessageController {

    @Autowired
    private MessageService messageService;

    @GetMapping("/list")
    public Result<PageResult<MessageVO>> list(@RequestParam Integer itemType, @RequestParam Long itemId,
                                               @RequestParam(defaultValue = "1") int page,
                                               @RequestParam(defaultValue = "10") int pageSize) {
        return Result.success(messageService.listByItem(itemType, itemId, page, pageSize));
    }

    @PostMapping
    public Result<MessageVO> create(HttpServletRequest request, @RequestBody Map<String, Object> body) {
        Long userId = (Long) request.getAttribute("userId");
        Integer itemType = (Integer) body.get("itemType");
        Long itemId = Long.valueOf(body.get("itemId").toString());
        String content = (String) body.get("content");
        return Result.success(messageService.create(itemType, itemId, userId, content));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(HttpServletRequest request, @PathVariable Long id) {
        Long userId = (Long) request.getAttribute("userId");
        messageService.delete(id, userId);
        return Result.success("删除成功");
    }
}