/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:47:00
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:47:03
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\service\admin\AuditService.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
package com.campus.lostfound.service.admin;

import com.campus.lostfound.common.BusinessException;
import com.campus.lostfound.entity.AuditLog;
import com.campus.lostfound.entity.LostItem;
import com.campus.lostfound.entity.FoundItem;
import com.campus.lostfound.mapper.LostItemMapper;
import com.campus.lostfound.mapper.FoundItemMapper;
import com.campus.lostfound.mapper.AuditLogMapper;
import com.campus.lostfound.mapper.MatchRecordMapper;
import com.campus.lostfound.service.MatchService;
import com.campus.lostfound.util.MatchUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@Service
public class AuditService {

    @Autowired
    private LostItemMapper lostItemMapper;
    @Autowired
    private FoundItemMapper foundItemMapper;
    @Autowired
    private AuditLogMapper auditLogMapper;
    @Autowired
    private MatchService matchService;

    public enum AuditAction {
        APPROVE(1), REJECT(2);
        public final int code;
        AuditAction(int code) { this.code = code; }
    }

    @Transactional
    public void auditLost(Long adminId, Long itemId, int action, String reason) {
        LostItem item = lostItemMapper.selectById(itemId);
        if (item == null) {
            throw new BusinessException("失物不存在");
        }
        if (item.getStatus() != 0) {
            throw new BusinessException("物品已审核");
        }

        int newStatus = action == 1 ? 1 : 3;
        lostItemMapper.updateStatus(itemId, newStatus);
        lostItemMapper.updateById(item);
        item.setStatus(newStatus);
        item.setAuditorId(adminId);
        item.setAuditTime(new Date());
        item.setAuditReason(reason);

        AuditLog log = new AuditLog();
        log.setAdminId(adminId);
        log.setItemType(1);
        log.setItemId(itemId);
        log.setAction(action);
        log.setReason(reason);
        auditLogMapper.insert(log);

        // 审核通过后自动匹配
        if (action == 1) {
            matchService.checkByLostItem(itemId);
        }
    }

    @Transactional
    public void auditFound(Long adminId, Long itemId, int action, String reason) {
        FoundItem item = foundItemMapper.selectById(itemId);
        if (item == null) {
            throw new BusinessException("招领不存在");
        }
        if (item.getStatus() != 0) {
            throw new BusinessException("物品已审核");
        }

        int newStatus = action == 1 ? 1 : 3;
        foundItemMapper.updateStatus(itemId, newStatus);
        foundItemMapper.updateById(item);
        item.setStatus(newStatus);
        item.setAuditorId(adminId);
        item.setAuditTime(new Date());
        item.setAuditReason(reason);

        AuditLog log = new AuditLog();
        log.setAdminId(adminId);
        log.setItemType(2);
        log.setItemId(itemId);
        log.setAction(action);
        log.setReason(reason);
        auditLogMapper.insert(log);

        if (action == 1) {
            matchService.checkByFoundItem(itemId);
        }
    }
}