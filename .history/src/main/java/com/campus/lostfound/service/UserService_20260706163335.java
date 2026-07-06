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