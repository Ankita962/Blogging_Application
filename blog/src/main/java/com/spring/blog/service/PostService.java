package com.spring.blog.service;

import java.util.List;

import com.spring.blog.entity.Post;
import com.spring.blog.payloads.PostDto;
import com.spring.blog.payloads.PostResponse;

public interface PostService {
	
 //	create
	
	PostDto createPost(PostDto postDto, Integer userId, Integer categoryId);
	
 //	update
	
	PostDto updatePost(PostDto postDto, Integer postId);
	
 //	delete
	
	void  deletePost(Integer postId);
	
 //	get all post
	
	
	PostResponse getAllPost(Integer pageNumber,Integer pageSize, String sortBy,String sortDir);
	
 //	get by id
	
	PostDto getPostById(Integer postId);
	
 //get all post by category
	
	List<PostDto> getPostByCategory(Integer categoryId);
	
//	 get All post by user
	
	List<PostDto> getPostByUser(Integer userId);
	
//	 serach Post
	
	List<PostDto> searchPosts(String keyword);
	
 
}
