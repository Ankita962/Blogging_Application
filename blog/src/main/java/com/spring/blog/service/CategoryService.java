package com.spring.blog.service;

import java.util.List;

import com.spring.blog.entity.Category;
import com.spring.blog.payloads.CategoryDto;

public interface CategoryService {
	
    //create
	 CategoryDto createCategory(CategoryDto categoryDto);
	
	//update
	 CategoryDto updateCategory(CategoryDto categoryDto,Integer categoryId);
	
	//delete
	  void deleteCategory(Integer categoryId);
		 
	//Get
	   CategoryDto getCategory(Integer categoryId);
	   
	//GetAll
	 List<CategoryDto> getCategories();
		
		
}	
