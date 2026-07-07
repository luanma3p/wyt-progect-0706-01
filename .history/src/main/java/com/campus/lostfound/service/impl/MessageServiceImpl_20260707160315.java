/*
 * @Author: error: error: git config user.name & please set dead value or install git && error: git config user.email & please set dead value or install git & please set dead value or install git
 * @Date: 2026-07-06 16:44:27
 * @LastEditors: error: error: git config user.name & please set dead value or install git && error: git config user.email & please set dead value or install git & please set dead value or install git
 * @LastEditTime: 2026-07-07 16:03:14
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\service\impl\MessageServiceImpl.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
package com.campus.lostfound.service.impl;

import com.campus.lostfound.common.BusinessException;
import com.campus.lostfound.common.PageResult;
import com.campus.lostfound.entity.FoundItem;
import com.campus.lostfound.entity.LostItem;
import com.campus.lostfound.entity.Message;
import com.campus.lostfound.entity.User;
import com.campus.lostfound.mapper.FoundItemMapper;
import com.campus.lostfound.mapper.LostItemMapper;
import com.campus.lostfound.mapper.MessageMapper;
import com.campus.lostfound.mapper.UserMapper;
import com.campus.lostfound.service.MessageService;
import com.campus.lostfound.util.DateUtil;
import com.campus.lostfound.vo.MessageVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MessageServiceImpl implements MessageService {

    @Autowired
    private MessageMapper messageMapper;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private LostItemMapper lostItemMapper;
    @Autowired
    private FoundItemMapper foundItemMapper;

    @Override
    @Transactional
    public MessageVO create(Integer itemType, Long itemId, Long fromUserId, String content) {
        Long toUserId = null;
        if (itemType == 1) {
            LostItem lostItem = lostItemMapper.selectById(itemId);
            if (lostItem != null) {
                toUserId = lostItem.getUserId();
            }
        } else if (itemType == 2) {
            FoundItem foundItem = foundItemMapper.selectById(itemId);
            if (foundItem != null) {
                toUserId = foundItem.getUserId();
            }
        }

        Message msg = new Message();
        msg.setItemType(itemType);
        msg.setItemId(itemId);
        msg.setFromUserId(fromUserId);
        msg.setToUserId(toUserId);
        msg.setContent(content);
        messageMapper.insert(msg);
        return convertToVO(msg);
    }

    @Override
    public PageResult<MessageVO> listByItem(Integer itemType, Long itemId, int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        List<Message> messages = messageMapper.selectByItem(itemType, itemId, offset, pageSize);
        long total = messageMapper.countByItem(itemType, itemId);

        List<MessageVO> vos = messages.stream().map(this::convertToVO).collect(Collectors.toList());
        return new PageResult<>(vos, total, page, pageSize);
    }

    @Override
    public void delete(Long id, Long userId) {
        int rows = messageMapper.deleteById(id, userId);
        if (rows == 0) {
            throw new BusinessException("无权删除此留言");
        }
    }

    private MessageVO convertToVO(Message msg) {
        MessageVO vo = new MessageVO();
        vo.setId(msg.getId());
        vo.setItemType(msg.getItemType());
        vo.setItemId(msg.getItemId());
        vo.setFromUserId(msg.getFromUserId());
        vo.setContent(msg.getContent());
        vo.setCreatedAt(DateUtil.formatDateTime(msg.getCreatedAt()));

        User user = userMapper.selectById(msg.getFromUserId());
        if (user != null) {
            vo.setFromUsername(user.getUsername());
        }
        return vo;
    }
}