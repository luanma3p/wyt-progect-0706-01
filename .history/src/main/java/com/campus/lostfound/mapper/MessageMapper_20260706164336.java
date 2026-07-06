/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:43:31
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:43:34
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\mapper\MessageMapper.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
package com.campus.lostfound.mapper;

import com.campus.lostfound.entity.Message;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface MessageMapper {
    int insert(Message message);
    List<Message> selectByItem(@Param("itemType") Integer itemType, @Param("itemId") Long itemId,
                               @Param("offset") int offset, @Param("limit") int limit);
    long countByItem(@Param("itemType") Integer itemType, @Param("itemId") Long itemId);
    int deleteById(@Param("id") Long id, @Param("fromUserId") Long fromUserId);
}