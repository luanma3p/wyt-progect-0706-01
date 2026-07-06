/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:25:58
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:26:01
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\config\FileUploadConfig.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
package com.campus.lostfound.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FileUploadConfig {

    @Value("${file.upload.base-path:src/main/webapp/assets/uploads}")
    private String basePath;

    @Value("${file.upload.avatar-path:avatars}")
    private String avatarPath;

    @Value("${file.upload.item-path:items}")
    private String itemPath;

    @Value("${file.upload.base-url:/assets/uploads}")
    private String baseUrl;

    public String getBasePath() {
        return basePath;
    }

    public String getAvatarPath() {
        return basePath + "/" + avatarPath;
    }

    public String getItemPath() {
        return basePath + "/" + itemPath;
    }

    public String getAvatarUrl(String fileName) {
        return baseUrl + "/" + avatarPath + "/" + fileName;
    }

    public String getItemUrl(String fileName) {
        return baseUrl + "/" + itemPath + "/" + fileName;
    }
}