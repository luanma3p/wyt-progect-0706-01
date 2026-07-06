/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:24:05
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:24:08
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\common\BusinessException.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
package com.campus.lostfound.common;

public class BusinessException extends RuntimeException {
    private int code;

    public BusinessException(ResultCode resultCode) {
        super(resultCode.getMessage());
        this.code = resultCode.getCode();
    }

    public BusinessException(int code, String message) {
        super(message);
        this.code = code;
    }

    public BusinessException(String message) {
        super(message);
        this.code = ResultCode.BAD_REQUEST.getCode();
    }

    public int getCode() {
        return code;
    }
}