package com.recipeapp.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Recipe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(length = 2000)
    private String description;

    @Column(length = 10000)
    private String steps; 

    private Integer pointsReward = 10; 

    private Long creatorId; 

    private String status = "APPROVED"; // Simple default for now
}
