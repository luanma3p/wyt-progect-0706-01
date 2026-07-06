package com.campus.lostfound.mapper;

import com.campus.lostfound.entity.MatchRecord;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface MatchRecordMapper {
    int insert(MatchRecord record);
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
    List<MatchRecord> selectByLostItem(@Param("lostItemId") Long lostItemId);
    List<MatchRecord> selectByFoundItem(@Param("foundItemId") Long foundItemId);
    MatchRecord selectById(Long id);
    long countMatched();
}