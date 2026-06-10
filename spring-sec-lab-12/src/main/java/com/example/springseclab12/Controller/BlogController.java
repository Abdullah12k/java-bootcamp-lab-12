package com.example.springseclab12.Controller;

import com.example.springseclab12.Api.ApiResponse;
import com.example.springseclab12.Model.Blog;
import com.example.springseclab12.Model.User;
import com.example.springseclab12.Service.BlogService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/blog")
public class BlogController {

    private final BlogService blogService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllBlogs() {
        return ResponseEntity.status(200).body(blogService.getAllBlogs());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addBlog(@AuthenticationPrincipal User user,
                                  @RequestBody @Valid Blog blog) {
        blogService.addBlog(user, blog);
        return ResponseEntity.status(200).body(new ApiResponse("Blog added"));
    }

    @PutMapping("/update/{blogId}")
    public ResponseEntity<?> updateBlog(@AuthenticationPrincipal User user,
                                     @PathVariable Integer blogId,
                                     @RequestBody @Valid Blog blog) {
        blogService.updateBlog(user, blogId, blog);
        return ResponseEntity.status(200).body(new ApiResponse("Blog updated"));
    }

    @DeleteMapping("/delete/{blogId}")
    public ResponseEntity<?> deleteBlog(@AuthenticationPrincipal User user,
                                     @PathVariable Integer blogId) {
        blogService.deleteBlog(user, blogId);
        return ResponseEntity.status(200).body(new ApiResponse("Blog deleted"));
    }

    @GetMapping("/my-blogs")
    public ResponseEntity<?> getMyBlogs(@AuthenticationPrincipal User user) {
        return ResponseEntity.status(200).body(blogService.getMyBlogs(user));
    }

    @GetMapping("/get/{blogId}")
    public ResponseEntity<?> getBlogById(@PathVariable Integer blogId) {
        return ResponseEntity.status(200).body(blogService.getBlogById(blogId));
    }

    @GetMapping("/title/{title}")
    public ResponseEntity<?> getBlogByTitle(@PathVariable String title) {
        return ResponseEntity.status(200).body(blogService.getBlogByTitle(title));
    }
}