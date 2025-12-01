package com.billingsoftware.billingsoftware.controller;


import com.billingsoftware.billingsoftware.io.CategoryResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/categories")
public class CategoryController {


    @PostMapping
    public CategoryResponse addCategory(@RequestBody CategoryResponse categoryResponse){

    }


}
