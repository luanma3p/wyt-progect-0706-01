package com.campus.lostfound.service;

import com.campus.lostfound.common.PageResult;
import com.campus.lostfound.vo.MessageVO;

public interface MessageService {
    MessageVO create(Integer itemType, Long itemId, Long fromUserId, String content);
    PageResult<MessageVO> listByItem(Integer itemType, Long itemId, int page, int pageSize);
    void delete(Long id, Long userId);
}