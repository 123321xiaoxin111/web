package com.example.digitalmall.service;

import com.example.digitalmall.dto.LoginDTO;
import com.example.digitalmall.dto.LoginVO;
import com.example.digitalmall.dto.RegisterDTO;
import com.example.digitalmall.entity.User;

public interface UserService {

    void register(RegisterDTO dto);

    LoginVO login(LoginDTO dto);

    User getById(Long id);

    void updateUser(Long id, User user);
}