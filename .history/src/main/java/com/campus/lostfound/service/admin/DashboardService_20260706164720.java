/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:47:15
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:47:18
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\service\admin\DashboardService.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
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