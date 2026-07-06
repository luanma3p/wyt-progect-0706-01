/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:45:01
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:45:03
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\controller\MatchController.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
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