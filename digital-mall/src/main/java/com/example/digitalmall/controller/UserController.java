package com.example.digitalmall.controller;

import com.example.digitalmall.common.result.Result;
import com.example.digitalmall.dto.LoginDTO;
import com.example.digitalmall.dto.LoginVO;
import com.example.digitalmall.dto.RegisterDTO;
import com.example.digitalmall.entity.User;
import com.example.digitalmall.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public Result<Void> register(@Valid @RequestBody RegisterDTO dto) {
        userService.register(dto);
        return Result.success();
    }

    @PostMapping("/login")
    public Result<LoginVO> login(@Valid @RequestBody LoginDTO dto) {
        return Result.success(userService.login(dto));
    }

    @GetMapping("/info")
    public Result<User> info(@RequestAttribute("userId") Long userId) {
        return Result.success(userService.getById(userId));
    }

    @PutMapping("/update")
    public Result<Void> update(
            @RequestAttribute("userId") Long userId,
            @RequestBody User user) {
        userService.updateUser(userId, user);
        return Result.success();
    }
}