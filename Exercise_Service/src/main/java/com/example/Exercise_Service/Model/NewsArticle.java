package com.example.Exercise_Service.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NewsArticle {

    @NotEmpty(message = "id should be not empty")
    private String id;

    @NotEmpty(message = "title should be not empty")
    @Size(max = 100, message = "title length must be at most 100 characters")
    private String title;

    @NotEmpty(message = "author should be not empty")
    @Size(min = 5, max = 20, message = "author length must be between 5 and 20 characters")
    private String author;

    @NotEmpty(message = "content should be not empty")
    @Size(min = 201, message = "content length must be more than 200 characters")
    private String content;

    @NotEmpty(message = "category should be not empty")
    @Pattern(regexp = "^(politics|sports|technology)$",
            message = "category must be either politics, sports or technology only")
    private String category;

    @NotEmpty(message = "imageUrl should be not empty")
    private String imageUrl;

    @NotNull(message = "isPublished should be not null")
    @AssertFalse(message = "isPublished must be false by default")
    private Boolean isPublished = false;

    @JsonFormat(pattern = "yyyy/MM/dd HH:mm:ss")
    private LocalDateTime publishDate;
}