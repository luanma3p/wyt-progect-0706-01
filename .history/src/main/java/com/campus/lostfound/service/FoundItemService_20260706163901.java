package com.campus.lostfound.service;

import com.campus.lostfound.common.PageResult;
import com.campus.lostfound.dto.FoundItemPublishDTO;
import com.campus.lostfound.vo.FoundItemVO;

public interface FoundItemService {
    FoundItemVO publish(Long userId, FoundItemPublishDTO dto);
    FoundItemVO getDetail(Long id);
    PageResult<FoundItemVO> queryPage(String keyword, Integer categoryId, String startDate, String endDate,
                                      Integer status, Long userId, int page, int pageSize);
    void updateStatus(Long id, Integer status);
    FoundItemVO updateItem(Long id, Long userId, FoundItemPublishDTO dto);
}