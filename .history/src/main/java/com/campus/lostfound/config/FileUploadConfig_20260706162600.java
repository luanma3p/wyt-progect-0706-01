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