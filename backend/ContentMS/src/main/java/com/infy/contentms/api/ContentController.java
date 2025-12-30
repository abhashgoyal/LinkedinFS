package com.infy.contentms.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.infy.contentms.dto.ApiResponse;
import com.infy.contentms.dto.ArticleDTO;
import com.infy.contentms.dto.EngagementDTO;
import com.infy.contentms.dto.PostDTO;
import com.infy.contentms.service.ContentService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/content")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Content Management", description = "APIs for posts, articles, and engagement")
public class ContentController {

    private final ContentService contentService;

    @PostMapping("/posts")
   
    public ResponseEntity<ApiResponse<PostDTO>> createPost(@Valid @RequestBody PostDTO postDTO) {
        return ResponseEntity.ok(contentService.createPost(postDTO));
    }

    @PostMapping("/articles")
    
    public ResponseEntity<ApiResponse<ArticleDTO>> createArticle(@Valid @RequestBody ArticleDTO articleDTO) {
        return ResponseEntity.ok(contentService.createArticle(articleDTO));
    }

    @GetMapping("/posts/{postId}")
   
    public ResponseEntity<ApiResponse<PostDTO>> getPost(@PathVariable Long postId) {
        return ResponseEntity.ok(contentService.getPost(postId));
    }

    @GetMapping("/articles/{articleId}")
   
    public ResponseEntity<ApiResponse<ArticleDTO>> getArticle(@PathVariable Long articleId) {
        return ResponseEntity.ok(contentService.getArticle(articleId));
    }

    @PutMapping("/posts/{postId}")
   
    public ResponseEntity<ApiResponse<PostDTO>> updatePost(
            @PathVariable Long postId, @Valid @RequestBody PostDTO postDTO) {
        return ResponseEntity.ok(contentService.updatePost(postId, postDTO));
    }

    @PutMapping("/articles/{articleId}")
   
    public ResponseEntity<ApiResponse<ArticleDTO>> updateArticle(
            @PathVariable Long articleId, @Valid @RequestBody ArticleDTO articleDTO) {
        return ResponseEntity.ok(contentService.updateArticle(articleId, articleDTO));
    }

    @DeleteMapping("/posts/{postId}")
   
    public ResponseEntity<ApiResponse<Void>> deletePost(
            @PathVariable Long postId, @RequestParam Long userId) {
        return ResponseEntity.ok(contentService.deletePost(postId, userId));
    }

    @DeleteMapping("/articles/{articleId}")
   
    public ResponseEntity<ApiResponse<Void>> deleteArticle(
            @PathVariable Long articleId, @RequestParam Long userId) {
        return ResponseEntity.ok(contentService.deleteArticle(articleId, userId));
    }

    @GetMapping("/posts/recent")
   
    public ResponseEntity<ApiResponse<java.util.List<PostDTO>>> getRecentPosts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(contentService.getRecentPosts(page, size));
    }

    @GetMapping("/posts/popular")
    
    public ResponseEntity<ApiResponse<java.util.List<PostDTO>>> getPopularPosts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(contentService.getPopularPosts(page, size));
    }

    @GetMapping("/posts/user/{userId}")
   
    public ResponseEntity<ApiResponse<java.util.List<PostDTO>>> getUserPosts(@PathVariable Long userId) {
        return ResponseEntity.ok(contentService.getUserPosts(userId));
    }

    @GetMapping("/articles/user/{userId}")
    
    public ResponseEntity<ApiResponse<java.util.List<ArticleDTO>>> getUserArticles(@PathVariable Long userId) {
        return ResponseEntity.ok(contentService.getUserArticles(userId));
    }

    @GetMapping("/drafts")
   
    public ResponseEntity<ApiResponse<java.util.List<PostDTO>>> getDrafts(@RequestParam Long userId) {
        return ResponseEntity.ok(contentService.getDrafts(userId));
    }

    @PostMapping("/engage")
   
    public ResponseEntity<ApiResponse<EngagementDTO>> engage(@Valid @RequestBody EngagementDTO engagementDTO) {
        return ResponseEntity.ok(contentService.engage(engagementDTO));
    }
}