/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:23:48
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:23:51
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\common\ResultCode.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
package com.campus.lostfound.common;

public enum ResultCode {
    SUCCESS(200, "操作成功"),
    BAD_REQUEST(400, "参数错误"),
    UNAUTHORIZED(401, "未授权，请先登录"),
    FORBIDDEN(403, "权限不足"),
    NOT_FOUND(404, "资源不存在"),
    INTERNAL_ERROR(500, "服务器内部错误"),
    USERNAME_EXISTS(1001, "用户名已存在"),
    USERNAME_OR_PASSWORD_ERROR(1002, "用户名或密码错误"),
    USER_DISABLED(1003, "用户已被禁用"),
    OLD_PASSWORD_ERROR(1004, "原密码错误"),
    FILE_UPLOAD_FAILED(2001, "文件上传失败"),
    FILE_TYPE_NOT_ALLOWED(2002, "不支持的文件类型"),
    FILE_SIZE_EXCEEDED(2003, "文件大小超出限制"),
    ITEM_NOT_FOUND(3001, "物品不存在"),
    AUDIT_ACTION_INVALID(3002, "审核操作无效"),
    MATCH_NOT_FOUND(4001, "匹配记录不存在");

    private final int code;
    private final String message;

    ResultCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}