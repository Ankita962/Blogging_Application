package com.spring.blog.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.blog.entity.Category;
import com.spring.blog.entity.User;
import com.spring.blog.entity.Post;

public interface PostRepo extends JpaRepository<Post, Integer>{

	List<Post> findByUser(User user);
	List<Post> findByCategory(Category category);
	
	List <Post> findByTitleContaining(String title);
	

}
