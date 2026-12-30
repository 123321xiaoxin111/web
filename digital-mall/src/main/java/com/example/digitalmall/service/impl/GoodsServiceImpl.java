package com.example.digitalmall.service.impl;

import com.example.digitalmall.entity.Goods;
import com.example.digitalmall.mapper.GoodsMapper;
import com.example.digitalmall.service.GoodsService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GoodsServiceImpl implements GoodsService {

    private final GoodsMapper goodsMapper;

    public GoodsServiceImpl(GoodsMapper goodsMapper) {
        this.goodsMapper = goodsMapper;
    }

    @Override
    public List<Goods> list(Long categoryId, String keyword) {
        return goodsMapper.selectList(categoryId, keyword);
    }

    @Override
    public Goods getById(Long id) {
        return goodsMapper.selectById(id);
    }
}