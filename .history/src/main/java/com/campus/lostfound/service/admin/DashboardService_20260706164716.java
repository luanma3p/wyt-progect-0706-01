package com.campus.lostfound.service.admin;

import com.campus.lostfound.mapper.UserMapper;
import com.campus.lostfound.mapper.LostItemMapper;
import com.campus.lostfound.mapper.FoundItemMapper;
import com.campus.lostfound.mapper.MatchRecordMapper;
import com.campus.lostfound.vo.DashboardVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private LostItemMapper lostItemMapper;
    @Autowired
    private FoundItemMapper foundItemMapper;
    @Autowired
    private MatchRecordMapper matchRecordMapper;

    public DashboardVO getStats() {
        DashboardVO vo = new DashboardVO();
        vo.setUserCount(userMapper.countAll());
        vo.setLostCount(lostItemMapper.countAll());
        vo.setFoundCount(foundItemMapper.countAll());
        vo.setMatchedCount(matchRecordMapper.countMatched());
        vo.setPendingLost(lostItemMapper.countByStatus(0));
        vo.setPendingFound(foundItemMapper.countByStatus(0));
        return vo;
    }
}