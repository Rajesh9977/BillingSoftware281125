package com.billingsoftware.billingsoftware.service.impl;

import com.billingsoftware.billingsoftware.entity.CategoryEntity;
import com.billingsoftware.billingsoftware.io.CategoryResponse;
import com.billingsoftware.billingsoftware.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class CategoryServiceImpl implements CategoryService {

    @Override
    public CategoryResponse add(CategoryResponse categoryResponse){
        CategoryEntity newCategory = convertToEntity(request);

    }

    private CategoryEntity convertToEntity
}
