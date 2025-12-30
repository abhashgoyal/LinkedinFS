package com.infy.contentms.dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.infy.enums.ContentStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ArticleDTO {
    private Long id;

    @NotNull(message = "Please provide a valid userId")
    private Long userId;

    @NotBlank(message = "Please provide a valid title")
    private String title;

    @NotBlank(message = "Please provide a valid content")
    private String content;

    private List<String> hashtags = new ArrayList<>();
    private List<Long> mentions = new ArrayList<>();
    private Integer likes;
    private Integer comments;
    private Integer shares;
    private Integer views;
    private Boolean isPublished;
    private LocalDateTime scheduledAt;
    private Boolean isDraft;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}