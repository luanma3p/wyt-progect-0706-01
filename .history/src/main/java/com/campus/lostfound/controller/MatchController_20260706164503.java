package com.campus.lostfound.controller;

import com.campus.lostfound.common.Result;
import com.campus.lostfound.service.MatchService;
import com.campus.lostfound.vo.MatchResultVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/match")
public class MatchController {

    @Autowired
    private MatchService matchService;

    @GetMapping("/check/{lostItemId}")
    public Result<List<MatchResultVO>> checkByLost(@PathVariable Long lostItemId) {
        return Result.success(matchService.checkByLostItem(lostItemId));
    }

    @GetMapping("/check-by-found/{foundItemId}")
    public Result<List<MatchResultVO>> checkByFound(@PathVariable Long foundItemId) {
        return Result.success(matchService.checkByFoundItem(foundItemId));
    }

    @PutMapping("/{id}/confirm")
    public Result<Void> confirm(@PathVariable Long id) {
        matchService.confirmMatch(id);
        return Result.success("匹配确认成功");
    }

    @PutMapping("/{id}/reject")
    public Result<Void> reject(@PathVariable Long id) {
        matchService.rejectMatch(id);
        return Result.success("已排除该匹配");
    }
}