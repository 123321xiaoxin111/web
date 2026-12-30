package com.example.digitalmall.service;

import com.example.digitalmall.dto.AddressDTO;
import com.example.digitalmall.entity.Address;

import java.util.List;

public interface AddressService {

    List<Address> list(Long userId);

    void add(Long userId, AddressDTO dto);

    void update(Long userId, Long id, AddressDTO dto);

    void delete(Long userId, Long id);

    void setDefault(Long userId, Long id);
}