/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:33:02
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:33:04
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\mapper\UserMapper.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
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