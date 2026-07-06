/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:34:24
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:34:27
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\service\FileService.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
package com.campus.lostfound.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileService {
    String uploadImage(MultipartFile file, String subDir);
}