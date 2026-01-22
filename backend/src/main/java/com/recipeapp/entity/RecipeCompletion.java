package com.recipeapp.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class RecipeCompletion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private Long recipeId;

    private String proofImageUrl;

    private String proofVideoUrl;

    private LocalDateTime completionDate = LocalDateTime.now();
    
    private String status = "PENDING"; // PENDING, ACCEPTED, REJECTED
}
