package com.campus.lostfound.mapper;

import com.campus.lostfound.entity.ItemCategory;
import java.util.List;

public interface CategoryMapper {
    List<ItemCategory> selectAll();
    ItemCategory selectById(Integer id);
}