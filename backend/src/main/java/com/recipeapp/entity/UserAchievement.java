package com.recipeapp.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class UserAchievement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many-to-One relationship with User
    private Long userId;

    // Many-to-One relationship with Achievement
    private Long achievementId;

    private LocalDateTime unlockedAt = LocalDateTime.now();
}
