/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:44:15
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:44:19
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\service\MessageService.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
package com.campus.lostfound.service;

import com.campus.lostfound.common.PageResult;
import com.campus.lostfound.vo.MessageVO;

public interface MessageService {
    MessageVO create(Integer itemType, Long itemId, Long fromUserId, String content);
    PageResult<MessageVO> listByItem(Integer itemType, Long itemId, int page, int pageSize);
    void delete(Long id, Long userId);
}