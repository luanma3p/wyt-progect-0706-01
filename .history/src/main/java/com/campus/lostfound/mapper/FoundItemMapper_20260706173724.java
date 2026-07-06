/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:36:55
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:36:57
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\mapper\FoundItemMapper.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
package com.campus.lostfound.mapper;

import com.campus.lostfound.entity.FoundItem;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface FoundItemMapper {
    int insert(FoundItem item);
    int updateById(FoundItem item);
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
    int updateAudit(@Param("id") Long id, @Param("status") Integer status, @Param("auditorId") Long auditorId, @Param("auditReason") String auditReason);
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