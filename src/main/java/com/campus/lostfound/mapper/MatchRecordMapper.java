/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:43:43
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:43:45
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\mapper\MatchRecordMapper.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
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
    int countByPair(@Param("lostItemId") Long lostItemId, @Param("foundItemId") Long foundItemId);
}