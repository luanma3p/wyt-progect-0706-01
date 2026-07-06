/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:38:59
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:39:01
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\service\FoundItemService.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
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