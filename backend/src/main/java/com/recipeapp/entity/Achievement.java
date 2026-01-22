package com.recipeapp.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Achievement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; // e.g., "First Dish", "Master Chef"

    private String description;

    private String iconUrl;

    // Type of condition to unlock this achievement
    // e.g., "POINTS_THRESHOLD", "RECIPES_COMPLETED_COUNT", "RECIPES_UPLOADED_COUNT"
    private String conditionType; 

    private Integer conditionValue; // e.g., 1000 (points), 10 (recipes)
}
