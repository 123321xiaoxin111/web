package com.example.digitalmall.service.impl;

import com.example.digitalmall.entity.Category;
import com.example.digitalmall.mapper.CategoryMapper;
import com.example.digitalmall.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryMapper categoryMapper;

    public CategoryServiceImpl(CategoryMapper categoryMapper) {
        this.categoryMapper = categoryMapper;
    }

    @Override
    public List<Category> listAll() {
        return categoryMapper.selectAll();
    }
}