package com.recipeapp.controller;

import com.recipeapp.dto.UserDTO;
import com.recipeapp.entity.User;
import com.recipeapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin
public class RecipeUserController { // Renamed to avoid confusion

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public UserDTO login(@RequestBody User loginUser) {
        System.out.println("=== 登录请求 ===");
        System.out.println("前端发送的用户名: " + loginUser.getUsername());
        System.out.println("前端发送的密码: " + loginUser.getPassword());
        
        User user = userRepository.findByUsername(loginUser.getUsername());
        
        if (user == null) {
            System.out.println("错误: 用户不存在");
            throw new RuntimeException("Invalid credentials");
        }
        
        System.out.println("数据库中的用户名: " + user.getUsername());
        System.out.println("数据库中的密码: " + user.getPassword());
        System.out.println("密码是否匹配: " + (user.getPassword() != null && user.getPassword().equals(loginUser.getPassword())));
        
        if (user.getPassword() != null && user.getPassword().equals(loginUser.getPassword())) {
            System.out.println("登录成功!");
            return new UserDTO(user.getId(), user.getUsername(), user.getPoints(), user.getLevel());
        }
        
        System.out.println("错误: 密码不匹配");
        throw new RuntimeException("Invalid credentials");
    }

    @PostMapping("/register")
    public UserDTO register(@RequestBody User user) {
        System.out.println("=== 注册请求 ===");
        System.out.println("用户名: " + user.getUsername());
        System.out.println("密码: " + user.getPassword());
        
        if (user.getPoints() == null) user.setPoints(0);
        if (user.getLevel() == null) user.setLevel("Novice");
        
        User savedUser = userRepository.save(user);
        System.out.println("注册成功! 用户ID: " + savedUser.getId());
        
        return new UserDTO(savedUser.getId(), savedUser.getUsername(), savedUser.getPoints(), savedUser.getLevel());
    }
    
    @GetMapping("/{id}")
    public UserDTO getUser(@PathVariable Long id) {
        User user = userRepository.findById(id).orElse(null);
        if (user != null) {
            return new UserDTO(user.getId(), user.getUsername(), user.getPoints(), user.getLevel());
        }
        return null;
    }
}
