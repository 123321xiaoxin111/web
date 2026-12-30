package com.example.digitalmall.mapper;

import com.example.digitalmall.entity.Address;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface AddressMapper {

    List<Address> selectByUserId(@Param("userId") Long userId);

    Address selectByIdAndUserId(
            @Param("id") Long id,
            @Param("userId") Long userId
    );

    int insert(Address address);

    int updateByIdAndUserId(Address address);

    int deleteByIdAndUserId(
            @Param("id") Long id,
            @Param("userId") Long userId
    );

    int clearDefault(@Param("userId") Long userId);

    int setDefault(
            @Param("id") Long id,
            @Param("userId") Long userId
    );
}