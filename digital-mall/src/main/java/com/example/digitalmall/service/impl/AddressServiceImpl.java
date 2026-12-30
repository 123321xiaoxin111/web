package com.example.digitalmall.service.impl;

import com.example.digitalmall.dto.AddressDTO;
import com.example.digitalmall.entity.Address;
import com.example.digitalmall.mapper.AddressMapper;
import com.example.digitalmall.service.AddressService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AddressServiceImpl implements AddressService {

    private final AddressMapper addressMapper;

    public AddressServiceImpl(AddressMapper addressMapper) {
        this.addressMapper = addressMapper;
    }

    @Override
    public List<Address> list(Long userId) {
        return addressMapper.selectByUserId(userId);
    }

    @Override
    @Transactional
    public void add(Long userId, AddressDTO dto) {
        Address address = new Address();
        address.setUserId(userId);
        address.setReceiver(dto.getReceiver());
        address.setPhone(dto.getPhone());
        address.setProvince(dto.getProvince());
        address.setCity(dto.getCity());
        address.setDistrict(dto.getDistrict());
        address.setDetail(dto.getDetail());
        address.setIsDefault(dto.getIsDefault() == null ? 0 : dto.getIsDefault());

        if (address.getIsDefault() == 1) {
            addressMapper.clearDefault(userId);
        }

        addressMapper.insert(address);
    }

    @Override
    @Transactional
    public void update(Long userId, Long id, AddressDTO dto) {
        Address exist = addressMapper.selectByIdAndUserId(id, userId);
        if (exist == null) {
            throw new RuntimeException("地址不存在");
        }

        Address address = new Address();
        address.setId(id);
        address.setUserId(userId);
        address.setReceiver(dto.getReceiver());
        address.setPhone(dto.getPhone());
        address.setProvince(dto.getProvince());
        address.setCity(dto.getCity());
        address.setDistrict(dto.getDistrict());
        address.setDetail(dto.getDetail());
        address.setIsDefault(dto.getIsDefault());

        if (dto.getIsDefault() != null && dto.getIsDefault() == 1) {
            addressMapper.clearDefault(userId);
        }

        addressMapper.updateByIdAndUserId(address);
    }

    @Override
    public void delete(Long userId, Long id) {
        int rows = addressMapper.deleteByIdAndUserId(id, userId);
        if (rows == 0) {
            throw new RuntimeException("地址不存在或无权删除");
        }
    }

    @Override
    @Transactional
    public void setDefault(Long userId, Long id) {
        Address address = addressMapper.selectByIdAndUserId(id, userId);
        if (address == null) {
            throw new RuntimeException("地址不存在");
        }

        addressMapper.clearDefault(userId);
        addressMapper.setDefault(id, userId);
    }
}