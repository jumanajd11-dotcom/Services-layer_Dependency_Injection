package com.example.Exercise_Service.Controller;

import com.example.Exercise_Service.Api.ApiResponse;
import com.example.Exercise_Service.Model.NewsArticle;
import com.example.Exercise_Service.Service.NewsArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

    @RestController
    @RequestMapping("/api/v1/news-article")
    @RequiredArgsConstructor
    public class NewsArticleController {

        private final NewsArticleService newsArticleService;

        // 1: Get all
        @GetMapping("/get")
        public ResponseEntity<?> getNewsArticles() {
            return ResponseEntity.status(200).body(newsArticleService.getNewsArticles());
        }

        // 2: Add
        @PostMapping("/add")
        public ResponseEntity<?> addNewsArticle(@RequestBody @Valid NewsArticle newsArticle, Errors errors) {
            if (errors.hasErrors()) {
                String message = errors.getFieldError().getDefaultMessage();
                return ResponseEntity.status(400).body(new ApiResponse(message));
            }
            newsArticleService.addNewsArticle(newsArticle);
            return ResponseEntity.status(200).body(new ApiResponse("successfully added article"));
        }

        // 3: Update
        @PutMapping("/update/{id}")
        public ResponseEntity<?> updateNewsArticle(@PathVariable String id, @RequestBody @Valid NewsArticle newsArticle, Errors errors) {
            if (errors.hasErrors()) {
                String message = errors.getFieldError().getDefaultMessage();
                return ResponseEntity.status(400).body(new ApiResponse(message));
            }
            if (newsArticleService.updateNewsArticle(id, newsArticle)) {
                return ResponseEntity.status(200).body(new ApiResponse("successfully updated article"));
            }
            return ResponseEntity.status(404).body(new ApiResponse("article not found"));
        }

        // 4: Delete
        @DeleteMapping("/delete/{id}")
        public ResponseEntity<?> deleteNewsArticle(@PathVariable String id) {
            if (newsArticleService.deleteNewsArticle(id)) {
                return ResponseEntity.status(200).body(new ApiResponse("successfully deleted article"));
            }
            return ResponseEntity.status(404).body(new ApiResponse("article not found"));
        }

        // 5: Publish
        @PutMapping("/publish/{id}")
        public ResponseEntity<?> publishNewsArticle(@PathVariable String id) {
            if (newsArticleService.publishNewsArticle(id)) {
                return ResponseEntity.status(200).body(new ApiResponse("successfully published article"));
            }
            return ResponseEntity.status(404).body(new ApiResponse("article not found"));
        }

        // 6: Get all published
        @GetMapping("/get-published")
        public ResponseEntity<?> getPublishedNewsArticles() {
            return ResponseEntity.status(200).body(newsArticleService.getPublishedNewsArticles());
        }

        // 7: Get by category
        @GetMapping("/get-category/{category}")
        public ResponseEntity<?> getNewsArticlesByCategory(@PathVariable String category) {
            return ResponseEntity.status(200).body(newsArticleService.getNewsArticlesByCategory(category));
        }
    }

