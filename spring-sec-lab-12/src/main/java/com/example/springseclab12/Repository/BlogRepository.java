package com.example.springseclab12.Repository;

import com.example.springseclab12.Model.Blog;
import com.example.springseclab12.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BlogRepository extends JpaRepository<Blog, Integer> {

    Blog findBlogById(Integer id);

    Blog findBlogByTitle(String title);

    List<Blog> findBlogsByUser(User user);
}