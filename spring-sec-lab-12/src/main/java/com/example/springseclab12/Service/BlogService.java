package com.example.springseclab12.Service;

import com.example.springseclab12.Api.ApiException;
import com.example.springseclab12.Model.Blog;
import com.example.springseclab12.Model.User;
import com.example.springseclab12.Repository.BlogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class BlogService {

    private final BlogRepository blogRepository;

    public List<Blog> getAllBlogs() {
        return blogRepository.findAll();
    }

    public void addBlog(User user, Blog blog) {
        blog.setUser(user);
        blogRepository.save(blog);
    }

    public void updateBlog(User user, Integer blogId, Blog blog) {
        Blog oldBlog = blogRepository.findBlogById(blogId);

        if (oldBlog == null) {
            throw new ApiException("Blog not found");
        }

        if (!oldBlog.getUser().getId().equals(user.getId())) {
            throw new ApiException("You cannot update this blog");
        }

        oldBlog.setTitle(blog.getTitle());
        oldBlog.setBody(blog.getBody());

        blogRepository.save(oldBlog);
    }

    public void deleteBlog(User user, Integer blogId) {
        Blog blog = blogRepository.findBlogById(blogId);

        if (blog == null) {
            throw new ApiException("Blog not found");
        }

        if (!blog.getUser().getId().equals(user.getId())) {
            throw new ApiException("You cannot delete this blog");
        }

        blogRepository.delete(blog);
    }

    public List<Blog> getMyBlogs(User user) {
        return blogRepository.findBlogsByUser(user);
    }

    public Blog getBlogById(Integer blogId) {
        Blog blog = blogRepository.findBlogById(blogId);

        if (blog == null) {
            throw new ApiException("Blog not found");
        }

        return blog;
    }

    public Blog getBlogByTitle(String title) {
        Blog blog = blogRepository.findBlogByTitle(title);

        if (blog == null) {
            throw new ApiException("Blog not found");
        }

        return blog;
    }
}