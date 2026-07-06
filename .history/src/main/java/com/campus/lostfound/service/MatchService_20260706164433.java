package com.campus.lostfound.service;

import com.campus.lostfound.vo.MatchResultVO;

import java.util.List;

public interface MatchService {
    List<MatchResultVO> checkByLostItem(Long lostItemId);
    List<MatchResultVO> checkByFoundItem(Long foundItemId);
    void confirmMatch(Long matchId);
    void rejectMatch(Long matchId);
}