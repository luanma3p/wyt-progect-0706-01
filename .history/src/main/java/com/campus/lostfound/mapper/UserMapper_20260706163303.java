package com.campus.lostfound.mapper;

import com.campus.lostfound.entity.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserMapper {
    int insert(User user);
    int updateById(User user);
    int updatePassword(@Param("id") Long id, @Param("password") String password);
    int updateAvatar(@Param("id") Long id, @Param("avatar") String avatar);
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
    User selectById(Long id);
    User selectByUsername(String username);
    int countByUsername(String username);
    List<User> selectByPage(@Param("keyword") String keyword, @Param("status") Integer status,
                            @Param("offset") int offset, @Param("limit") int limit);
    long countByCondition(@Param("keyword") String keyword, @Param("status") Integer status);
    int deleteById(Long id);
    long countAll();
}