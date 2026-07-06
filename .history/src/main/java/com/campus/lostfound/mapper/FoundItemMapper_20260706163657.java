package com.campus.lostfound.mapper;

import com.campus.lostfound.entity.FoundItem;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface FoundItemMapper {
    int insert(FoundItem item);
    int updateById(FoundItem item);
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
    int incrementViewCount(Long id);
    FoundItem selectById(Long id);
    List<FoundItem> selectByPage(@Param("keyword") String keyword, @Param("categoryId") Integer categoryId,
                                 @Param("startDate") String startDate, @Param("endDate") String endDate,
                                 @Param("status") Integer status, @Param("userId") Long userId,
                                 @Param("offset") int offset, @Param("limit") int limit);
    long countByCondition(@Param("keyword") String keyword, @Param("categoryId") Integer categoryId,
                          @Param("startDate") String startDate, @Param("endDate") String endDate,
                          @Param("status") Integer status, @Param("userId") Long userId);
    long countByStatus(@Param("status") Integer status);
    long countAll();
}