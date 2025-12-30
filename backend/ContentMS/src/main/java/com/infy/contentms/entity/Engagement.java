package com.infy.contentms.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

import com.infy.enums.ContentStatus; 
import com.infy.enums.ContentType;
import com.infy.enums.EngagementType;

@Entity
@Table(name = "engagements")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Engagement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private Long contentId;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private EngagementType type;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ContentType contentType;

    private String comment;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

   

}