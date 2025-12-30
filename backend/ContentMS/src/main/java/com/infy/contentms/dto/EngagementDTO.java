package com.infy.contentms.dto;

import java.lang.System.Logger;
import java.time.LocalDateTime;
import java.util.List;

import com.infy.enums.ContentStatus;
import com.infy.enums.ContentType;
import com.infy.enums.EngagementType;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EngagementDTO {
    private Long id;

    @NotNull(message = "Please provide a valid userId")
    private Long userId;

    @NotNull(message = "Please provide a valid contentId")
    private Long contentId;

    @NotNull(message = "Please provide a valid type")
    private EngagementType type;

    @NotNull(message = "Please provide a valid contentType")
    private ContentType contentType; 

    private String comment;
    private LocalDateTime createdAt;
}