package com.campus.lostfound.service.impl;

import com.campus.lostfound.entity.ItemCategory;
import com.campus.lostfound.mapper.CategoryMapper;
import com.campus.lostfound.service.CategoryService;
import com.campus.lostfound.vo.CategoryVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public List<CategoryVO> listAll() {
        return categoryMapper.selectAll().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    private CategoryVO convertToVO(ItemCategory entity) {
        CategoryVO vo = new CategoryVO();
        vo.setId(entity.getId());
        vo.setName(entity.getName());
        vo.setIcon(entity.getIcon());
        vo.setSortOrder(entity.getSortOrder());
        return vo;
    }
}