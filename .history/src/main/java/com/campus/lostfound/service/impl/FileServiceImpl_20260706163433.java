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