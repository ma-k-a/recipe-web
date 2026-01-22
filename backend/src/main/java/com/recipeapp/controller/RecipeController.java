package com.recipeapp.controller;

import com.recipeapp.entity.*;
import com.recipeapp.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/recipes")
@CrossOrigin
public class RecipeController {

    @Autowired
    private RecipeRepository recipeRepository;

    @Autowired
    private RecipeCompletionRepository completionRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public List<Recipe> getAllRecipes() {
        return recipeRepository.findAll();
    }

    @PostMapping
    public Recipe createRecipe(@RequestBody Recipe recipe) {
        System.out.println("=== 创建食谱 ===");
        System.out.println("食谱名称: " + recipe.getName());
        System.out.println("创建者ID: " + recipe.getCreatorId());
        System.out.println("奖励积分: " + recipe.getPointsReward());
        
        // 保存食谱
        Recipe savedRecipe = recipeRepository.save(recipe);
        
        // 给上传者奖励积分（上传食谱奖励10分）
        if (recipe.getCreatorId() != null) {
            User creator = userRepository.findById(recipe.getCreatorId()).orElse(null);
            if (creator != null) {
                int uploadBonus = 10; // 上传食谱奖励10分
                creator.setPoints(creator.getPoints() + uploadBonus);
                checkLevelUp(creator);
                userRepository.save(creator);
                System.out.println("上传者获得 " + uploadBonus + " 积分，当前总积分: " + creator.getPoints());
            }
        }
        
        return savedRecipe;
    }

    @PostMapping("/{id}/complete")
    public RecipeCompletion completeRecipe(@PathVariable Long id, @RequestBody RecipeCompletion completion) {
        completion.setRecipeId(id);
        // Simulate audit passed
        completion.setStatus("ACCEPTED");
        
        Recipe recipe = recipeRepository.findById(id).orElseThrow(() -> new RuntimeException("Recipe not found"));
        User user = userRepository.findById(completion.getUserId()).orElseThrow(() -> new RuntimeException("User not found"));
        
        // Gamification Logic: Award Points
        user.setPoints(user.getPoints() + recipe.getPointsReward());
        checkLevelUp(user);
        userRepository.save(user);
        
        return completionRepository.save(completion);
    }

    private void checkLevelUp(User user) {
        int points = user.getPoints();
        if (points > 1000) user.setLevel("Master Chef");
        else if (points > 500) user.setLevel("Chef");
        else if (points > 100) user.setLevel("Apprentice");
        else user.setLevel("Novice");
    }
}
