package com.campus.lostfound.service.impl;

import com.campus.lostfound.common.BusinessException;
import com.campus.lostfound.common.ResultCode;
import com.campus.lostfound.entity.FoundItem;
import com.campus.lostfound.entity.LostItem;
import com.campus.lostfound.entity.MatchRecord;
import com.campus.lostfound.mapper.FoundItemMapper;
import com.campus.lostfound.mapper.LostItemMapper;
import com.campus.lostfound.mapper.MatchRecordMapper;
import com.campus.lostfound.service.MatchService;
import com.campus.lostfound.util.MatchUtil;
import com.campus.lostfound.vo.MatchResultVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MatchServiceImpl implements MatchService {

    @Autowired
    private MatchRecordMapper matchRecordMapper;
    @Autowired
    private LostItemMapper lostItemMapper;
    @Autowired
    private FoundItemMapper foundItemMapper;

    @Override
    @Transactional
    public List<MatchResultVO> checkByLostItem(Long lostItemId) {
        LostItem lostItem = lostItemMapper.selectById(lostItemId);
        if (lostItem == null) {
            throw new BusinessException(ResultCode.ITEM_NOT_FOUND);
        }

        // 查询所有已发布的招领，进行匹配
        List<FoundItem> foundItems = foundItemMapper.selectByPage(
                null, null, null, null, 1, null, 0, 1000);

        List<MatchResultVO> results = new ArrayList<>();
        for (FoundItem foundItem : foundItems) {
            double score = MatchUtil.calculateMatchScore(lostItem, foundItem);
            if (score >= 60) {
                // Bug 6: 插入前检查是否已存在相同配对
                if (matchRecordMapper.countByPair(lostItemId, foundItem.getId()) > 0) {
                    continue;
                }

                MatchRecord record = new MatchRecord();
                record.setLostItemId(lostItemId);
                record.setFoundItemId(foundItem.getId());
                record.setMatchScore(score);
                record.setMatchReason(MatchUtil.generateMatchReason(lostItem, foundItem));
                matchRecordMapper.insert(record);

                MatchResultVO vo = new MatchResultVO();
                vo.setId(record.getId());
                vo.setLostItemId(lostItemId);
                vo.setLostItemName(lostItem.getItemName());
                vo.setFoundItemId(foundItem.getId());
                vo.setFoundItemName(foundItem.getItemName());
                vo.setMatchScore(score);
                vo.setMatchReason(record.getMatchReason());
                vo.setStatus(0);
                results.add(vo);
            }
        }
        results.sort((a, b) -> b.getMatchScore().compareTo(a.getMatchScore()));
        return results;
    }

    @Override
    @Transactional  // Bug 8: 添加事务保护
    public List<MatchResultVO> checkByFoundItem(Long foundItemId) {
        FoundItem foundItem = foundItemMapper.selectById(foundItemId);
        if (foundItem == null) {
            throw new BusinessException(ResultCode.ITEM_NOT_FOUND);
        }

        List<LostItem> lostItems = lostItemMapper.selectByPage(
                null, null, null, null, 1, null, 0, 1000);

        List<MatchResultVO> results = new ArrayList<>();
        for (LostItem lostItem : lostItems) {
            double score = MatchUtil.calculateMatchScore(lostItem, foundItem);
            if (score >= 60) {
                // Bug 6: 插入前检查是否已存在相同配对
                if (matchRecordMapper.countByPair(lostItem.getId(), foundItemId) > 0) {
                    continue;
                }

                MatchRecord record = new MatchRecord();
                record.setLostItemId(lostItem.getId());
                record.setFoundItemId(foundItemId);
                record.setMatchScore(score);
                record.setMatchReason(MatchUtil.generateMatchReason(lostItem, foundItem));
                matchRecordMapper.insert(record);

                MatchResultVO vo = new MatchResultVO();
                vo.setId(record.getId());
                vo.setLostItemId(lostItem.getId());
                vo.setLostItemName(lostItem.getItemName());
                vo.setFoundItemId(foundItemId);
                vo.setFoundItemName(foundItem.getItemName());
                vo.setMatchScore(score);
                vo.setMatchReason(record.getMatchReason());
                vo.setStatus(0);
                results.add(vo);
            }
        }
        results.sort((a, b) -> b.getMatchScore().compareTo(a.getMatchScore()));
        return results;
    }

    @Override
    @Transactional
    public void confirmMatch(Long matchId) {
        MatchRecord record = matchRecordMapper.selectById(matchId);
        if (record == null) {
            throw new BusinessException("匹配记录不存在");
        }
        matchRecordMapper.updateStatus(matchId, 1);
        lostItemMapper.updateStatus(record.getLostItemId(), 2);
        foundItemMapper.updateStatus(record.getFoundItemId(), 2);
    }

    @Override
    @Transactional
    public void rejectMatch(Long matchId) {
        // Bug 16: 验证匹配记录是否存在
        MatchRecord record = matchRecordMapper.selectById(matchId);
        if (record == null) {
            throw new BusinessException("匹配记录不存在");
        }
        matchRecordMapper.updateStatus(matchId, 2);
    }
}