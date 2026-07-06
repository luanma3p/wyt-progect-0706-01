package com.campus.lostfound.controller;

import com.campus.lostfound.common.Result;
import com.campus.lostfound.mapper.UserMapper;
import com.campus.lostfound.mapper.LostItemMapper;
import com.campus.lostfound.mapper.FoundItemMapper;
import com.campus.lostfound.mapper.MatchRecordMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/home")
public class HomeController {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private LostItemMapper lostItemMapper;
    @Autowired
    private FoundItemMapper foundItemMapper;
    @Autowired
    private MatchRecordMapper matchRecordMapper;

    /**
     * 公开统计接口 - 首页统计数据
     */
    @GetMapping("/stats")
    public Result stats() {
        Map<String, Object> data = new HashMap<>();
        data.put("userCount", userMapper.countAll());
        data.put("lostCount", lostItemMapper.countAll());
        data.put("foundCount", foundItemMapper.countAll());
        data.put("matchedCount", matchRecordMapper.countMatched());
        return Result.success(data);
    }
}