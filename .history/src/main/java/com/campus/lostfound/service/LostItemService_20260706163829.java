package com.campus.lostfound.service;

import com.campus.lostfound.common.PageResult;
import com.campus.lostfound.dto.LostItemPublishDTO;
import com.campus.lostfound.vo.LostItemVO;

public interface LostItemService {
    LostItemVO publish(Long userId, LostItemPublishDTO dto);
    LostItemVO getDetail(Long id);
    PageResult<LostItemVO> queryPage(String keyword, Integer categoryId, String startDate, String endDate,
                                     Integer status, Long userId, int page, int pageSize);
    void updateStatus(Long id, Integer status);
    LostItemVO updateItem(Long id, Long userId, LostItemPublishDTO dto);
}