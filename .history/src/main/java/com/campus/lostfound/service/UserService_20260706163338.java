/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:33:34
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:33:36
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\service\UserService.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
package com.campus.lostfound.service;

import com.campus.lostfound.dto.*;
import com.campus.lostfound.vo.UserVO;

public interface UserService {
    UserVO register(UserRegisterDTO dto);
    Object login(UserLoginDTO dto);
    UserVO getProfile(Long userId);
    UserVO updateProfile(Long userId, UserUpdateDTO dto);
    void changePassword(Long userId, PasswordChangeDTO dto);
    String uploadAvatar(Long userId, String avatarUrl);
    boolean checkUsername(String username);
}