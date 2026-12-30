package com.example.digitalmall.controller;

import com.example.digitalmall.common.result.Result;
import com.example.digitalmall.dto.AddressDTO;
import com.example.digitalmall.entity.Address;
import com.example.digitalmall.service.AddressService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/address")
public class AddressController {

    private final AddressService addressService;

    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    @GetMapping("/list")
    public Result<List<Address>> list(
            @RequestAttribute("userId") Long userId) {
        return Result.success(addressService.list(userId));
    }

    @PostMapping("/add")
    public Result<Void> add(
            @RequestAttribute("userId") Long userId,
            @Valid @RequestBody AddressDTO dto) {
        addressService.add(userId, dto);
        return Result.success();
    }

    @PutMapping("/update/{id}")
    public Result<Void> update(
            @RequestAttribute("userId") Long userId,
            @PathVariable Long id,
            @Valid @RequestBody AddressDTO dto) {
        addressService.update(userId, id, dto);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result<Void> delete(
            @RequestAttribute("userId") Long userId,
            @PathVariable Long id) {
        addressService.delete(userId, id);
        return Result.success();
    }

    @PutMapping("/default/{id}")
    public Result<Void> setDefault(
            @RequestAttribute("userId") Long userId,
            @PathVariable Long id) {
        addressService.setDefault(userId, id);
        return Result.success();
    }
}