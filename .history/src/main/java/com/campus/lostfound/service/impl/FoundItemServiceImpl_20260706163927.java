package com.campus.lostfound.service.impl;

import com.campus.lostfound.common.BusinessException;
import com.campus.lostfound.common.PageResult;
import com.campus.lostfound.common.ResultCode;
import com.campus.lostfound.dto.FoundItemPublishDTO;
import com.campus.lostfound.entity.FoundItem;
import com.campus.lostfound.entity.ItemImage;
import com.campus.lostfound.entity.User;
import com.campus.lostfound.mapper.FoundItemMapper;
import com.campus.lostfound.mapper.ItemImageMapper;
import com.campus.lostfound.mapper.UserMapper;
import com.campus.lostfound.service.FoundItemService;
import com.campus.lostfound.util.DateUtil;
import com.campus.lostfound.vo.FoundItemVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FoundItemServiceImpl implements FoundItemService {

    @Autowired
    private FoundItemMapper foundItemMapper;
    @Autowired
    private ItemImageMapper itemImageMapper;
    @Autowired
    private UserMapper userMapper;

    private static final String STATUS_0 = "待审核";
    private static final String STATUS_1 = "已发布";
    private static final String STATUS_2 = "已归还";
    private static final String STATUS_3 = "审核不通过";

    @Override
    @Transactional
    public FoundItemVO publish(Long userId, FoundItemPublishDTO dto) {
        FoundItem item = new FoundItem();
        item.setUserId(userId);
        item.setCategoryId(dto.getCategoryId());
        item.setItemName(dto.getItemName());
        item.setDescription(dto.getDescription());
        item.setFoundLocation(dto.getFoundLocation());
        try {
            item.setFoundDate(new SimpleDateFormat("yyyy-MM-dd").parse(dto.getFoundDate()));
        } catch (ParseException e) {
            throw new BusinessException("日期格式错误");
        }
        item.setContactInfo(dto.getContactInfo());
        foundItemMapper.insert(item);

        if (dto.getImages() != null && !dto.getImages().isEmpty()) {
            List<ItemImage> images = new ArrayList<>();
            for (int i = 0; i < dto.getImages().size(); i++) {
                ItemImage img = new ItemImage();
                img.setItemType(2);
                img.setItemId(item.getId());
                img.setImageUrl(dto.getImages().get(i));
                img.setSortOrder(i);
                images.add(img);
            }
            itemImageMapper.batchInsert(images);
        }

        return getDetail(item.getId());
    }

    @Override
    public FoundItemVO getDetail(Long id) {
        FoundItem item = foundItemMapper.selectById(id);
        if (item == null) {
            throw new BusinessException(ResultCode.ITEM_NOT_FOUND);
        }
        foundItemMapper.incrementViewCount(id);
        return convertToVO(item);
    }

    @Override
    public PageResult<FoundItemVO> queryPage(String keyword, Integer categoryId, String startDate,
                                             String endDate, Integer status, Long userId, int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        List<FoundItem> items = foundItemMapper.selectByPage(keyword, categoryId, startDate, endDate,
                status, userId, offset, pageSize);
        long total = foundItemMapper.countByCondition(keyword, categoryId, startDate, endDate, status, userId);

        List<FoundItemVO> vos = items.stream().map(this::convertToVO).collect(Collectors.toList());
        return new PageResult<>(vos, total, page, pageSize);
    }

    @Override
    @Transactional
    public void updateStatus(Long id, Integer status) {
        foundItemMapper.updateStatus(id, status);
    }

    @Override
    @Transactional
    public FoundItemVO updateItem(Long id, Long userId, FoundItemPublishDTO dto) {
        FoundItem item = foundItemMapper.selectById(id);
        if (item == null || !item.getUserId().equals(userId)) {
            throw new BusinessException("无权限修改此物品");
        }
        item.setCategoryId(dto.getCategoryId());
        item.setItemName(dto.getItemName());
        item.setDescription(dto.getDescription());
        item.setFoundLocation(dto.getFoundLocation());
        try {
            item.setFoundDate(new SimpleDateFormat("yyyy-MM-dd").parse(dto.getFoundDate()));
        } catch (ParseException e) {
            throw new BusinessException("日期格式错误");
        }
        item.setContactInfo(dto.getContactInfo());
        foundItemMapper.updateById(item);

        itemImageMapper.deleteByItem(2, id);
        if (dto.getImages() != null && !dto.getImages().isEmpty()) {
            List<ItemImage> images = new ArrayList<>();
            for (int i = 0; i < dto.getImages().size(); i++) {
                ItemImage img = new ItemImage();
                img.setItemType(2);
                img.setItemId(id);
                img.setImageUrl(dto.getImages().get(i));
                img.setSortOrder(i);
                images.add(img);
            }
            itemImageMapper.batchInsert(images);
        }

        return getDetail(id);
    }

    private FoundItemVO convertToVO(FoundItem item) {
        FoundItemVO vo = new FoundItemVO();
        vo.setId(item.getId());
        vo.setUserId(item.getUserId());
        vo.setCategoryId(item.getCategoryId());
        vo.setItemName(item.getItemName());
        vo.setDescription(item.getDescription());
        vo.setFoundLocation(item.getFoundLocation());
        vo.setFoundDate(DateUtil.formatDate(item.getFoundDate()));
        vo.setContactInfo(item.getContactInfo());
        vo.setStatus(item.getStatus());
        vo.setAuditReason(item.getAuditReason());
        vo.setViewCount(item.getViewCount());
        vo.setCreatedAt(DateUtil.formatDateTime(item.getCreatedAt()));
        vo.setUpdatedAt(DateUtil.formatDateTime(item.getUpdatedAt()));

        switch (item.getStatus()) {
            case 0: vo.setStatusText(STATUS_0); break;
            case 1: vo.setStatusText(STATUS_1); break;
            case 2: vo.setStatusText(STATUS_2); break;
            case 3: vo.setStatusText(STATUS_3); break;
        }

        User user = userMapper.selectById(item.getUserId());
        if (user != null) {
            vo.setUsername(user.getUsername());
        }

        List<ItemImage> images = itemImageMapper.selectByItem(2, item.getId());
        vo.setImages(images.stream().map(ItemImage::getImageUrl).collect(Collectors.toList()));

        return vo;
    }
}