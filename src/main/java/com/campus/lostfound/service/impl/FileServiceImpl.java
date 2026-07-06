/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:34:31
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:34:33
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\service\impl\FileServiceImpl.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
package com.campus.lostfound.service.impl;

import com.campus.lostfound.common.BusinessException;
import com.campus.lostfound.common.ResultCode;
import com.campus.lostfound.config.FileUploadConfig;
import com.campus.lostfound.service.FileService;
import com.campus.lostfound.util.FileUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class FileServiceImpl implements FileService {

    @Autowired
    private FileUploadConfig fileUploadConfig;

    @Override
    public String uploadImage(MultipartFile file, String subDir) {
        if (file.isEmpty()) {
            throw new BusinessException("文件为空");
        }
        if (!FileUtil.isAllowedImageType(file.getContentType())) {
            throw new BusinessException(ResultCode.FILE_TYPE_NOT_ALLOWED);
        }
        if (!FileUtil.isFileSizeValid(file.getSize())) {
            throw new BusinessException(ResultCode.FILE_SIZE_EXCEEDED);
        }

        try {
            String uploadDir = fileUploadConfig.getBasePath() + "/" + subDir;
            String fileName = FileUtil.saveFile(file, uploadDir);
            return fileUploadConfig.getBaseUrl() + "/" + subDir + "/" + fileName;
        } catch (IOException e) {
            throw new BusinessException(ResultCode.FILE_UPLOAD_FAILED);
        }
    }
}