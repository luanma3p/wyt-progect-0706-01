/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:25:58
 * @LastEditors: error: error: git config user.name & please set dead value or install git && error: git config user.email & please set dead value or install git & please set dead value or install git
 * @LastEditTime: 2026-07-07 16:01:43
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\config\FileUploadConfig.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
package com.campus.lostfound.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FileUploadConfig {

    @Value("${file.upload.avatar-path:avatars}")
    private String avatarPath;

    @Value("${file.upload.item-path:items}")
    private String itemPath;

    @Value("${file.upload.base-url:/assets/uploads}")
    private String baseUrl;

    public String getAvatarPath() {
        return avatarPath;
    }

    public String getItemPath() {
        return itemPath;
    }

    public String getBaseUrl() {
        return baseUrl;
    }

    public String getAvatarUrl(String fileName) {
        return baseUrl + "/" + avatarPath + "/" + fileName;
    }

    public String getItemUrl(String fileName) {
        return baseUrl + "/" + itemPath + "/" + fileName;
    }
}