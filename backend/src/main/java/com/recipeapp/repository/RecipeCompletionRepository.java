package com.recipeapp.repository;
import com.recipeapp.entity.RecipeCompletion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RecipeCompletionRepository extends JpaRepository<RecipeCompletion, Long> {
    List<RecipeCompletion> findByUserId(Long userId);
}
