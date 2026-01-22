package com.spring.blog.service.impl;

import java.util.List;
//import java.util.Locale.Category;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.blog.entity.*;
import com.spring.blog.exception.ResourceNotFoundException;
import com.spring.blog.payloads.CategoryDto;
import com.spring.blog.repository.CategoryRepo;
import com.spring.blog.service.CategoryService;

	
@Service
public class CategoryServiceImpl implements CategoryService {
	
	
	@Autowired
	private CategoryRepo categoryRepo;

	@Autowired
	private ModelMapper modelMapper;
	
	
	@Override
	public CategoryDto createCategory(CategoryDto categoryDto) {
		Category cat=	this.modelMapper.map(categoryDto, Category.class) ; 
		Category addedCat=this.categoryRepo.save(cat);
		
		return this.modelMapper.map(addedCat, CategoryDto.class);				
	}

	@Override
	public CategoryDto updateCategory(CategoryDto categoryDto, Integer categoryId) {
	Category cat=this.categoryRepo.findById(categoryId)
			.orElseThrow(()-> new ResourceNotFoundException("Category","Category id", categoryId));
	cat.setCategoryTitle(categoryDto.getCategoryTitle()); 
	cat.setCategoryDescription(categoryDto.getCategoryDescription()); 
	Category updatedcat=this.categoryRepo.save(cat);
	
	return this.modelMapper.map(updatedcat, CategoryDto.class);
	}

	@Override
	public void deleteCategory(Integer categoryId) {
		Category cat=this.categoryRepo.findById(categoryId)
				.orElseThrow(()-> new ResourceNotFoundException("Category","Category Id", categoryId));
		this.categoryRepo.delete(cat);		
	}

	@Override
	public CategoryDto getCategory(Integer categoryId) {
	    Category cat = this.categoryRepo.findById(categoryId)
	        .orElseThrow(() -> new ResourceNotFoundException("Category", "Category Id", categoryId));

	    return this.modelMapper.map(cat, CategoryDto.class);
	}

	@Override

	public List<CategoryDto> getCategories() {

	    List<Category> categories = this.categoryRepo.findAll();

	    List<CategoryDto> collect = categories.stream()
	            .map(cat -> this.modelMapper.map(cat, CategoryDto.class))
	            .collect(Collectors.toList());

	    return collect;
	}


}
