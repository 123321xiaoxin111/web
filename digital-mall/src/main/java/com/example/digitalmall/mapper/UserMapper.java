package com.example.digitalmall.mapper;

import com.example.digitalmall.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper {

    User selectByUsername(@Param("username") String username);

    int insert(User user);

    User selectById(@Param("id") Long id);

    int updateById(User user);
}