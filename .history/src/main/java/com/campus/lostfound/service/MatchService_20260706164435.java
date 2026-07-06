/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:44:30
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:44:33
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\service\MatchService.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
package com.campus.lostfound.service;

import com.campus.lostfound.vo.MatchResultVO;

import java.util.List;

public interface MatchService {
    List<MatchResultVO> checkByLostItem(Long lostItemId);
    List<MatchResultVO> checkByFoundItem(Long foundItemId);
    void confirmMatch(Long matchId);
    void rejectMatch(Long matchId);
}