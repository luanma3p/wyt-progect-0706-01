package com.campus.lostfound.controller.admin;

import com.campus.lostfound.common.Result;
import com.campus.lostfound.mapper.*;
import com.campus.lostfound.service.admin.DashboardService;
import com.campus.lostfound.vo.DashboardVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    /**
     * 获取仪表盘统计数据
     */
    @GetMapping
    public Result<?> getStats() {
        DashboardVO vo = dashboardService.getStats();
        return Result.success(vo);
    }
}