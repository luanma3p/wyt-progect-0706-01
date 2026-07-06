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