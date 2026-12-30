package com.example.digitalmall.service;

import com.example.digitalmall.entity.Goods;

import java.util.List;

public interface GoodsService {

    List<Goods> list(Long categoryId, String keyword);

    Goods getById(Long id);
}