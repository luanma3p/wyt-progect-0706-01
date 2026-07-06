package com.campus.lostfound.mapper;

import com.campus.lostfound.entity.ItemImage;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ItemImageMapper {
    int insert(ItemImage image);
    int batchInsert(@Param("list") List<ItemImage> images);
    List<ItemImage> selectByItem(@Param("itemType") Integer itemType, @Param("itemId") Long itemId);
    int deleteByItem(@Param("itemType") Integer itemType, @Param("itemId") Long itemId);
}