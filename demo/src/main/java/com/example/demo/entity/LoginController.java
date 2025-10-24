package com.example.demo.entity;

import com.example.demo.entity.Result;
import com.example.demo.entity.User;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*") // 允许跨域访问
public class LoginController {

    // 模拟用户数据存储
    private List<User> users = new ArrayList<>();
    private Long idCounter = 1L;

    public LoginController() {
        // 初始化测试用户
        User testUser = new User();
        testUser.setId(idCounter++);
        testUser.setUsername("admin");
        testUser.setPassword("123456");
        testUser.setEmail("admin@example.com");
        testUser.setPhone("13800138000");
        users.add(testUser);
    }

    @PostMapping("/login")
    public Result<User> login(@RequestBody User loginUser) {
        for (User user : users) {
            if (user.getUsername().equals(loginUser.getUsername())
                    && user.getPassword().equals(loginUser.getPassword())) {
                return Result.success(user);
            }
        }
        return Result.error("用户名或密码错误");
    }

    @PostMapping("/register")
    public Result<User> register(@RequestBody User newUser) {
        // 检查用户名是否已存在
        for (User user : users) {
            if (user.getUsername().equals(newUser.getUsername())) {
                return Result.error("用户名已存在");
            }
        }

        // 创建新用户
        newUser.setId(idCounter++);
        users.add(newUser);
        return Result.success(newUser);
    }

    @GetMapping("/user/{id}")
    public Result<User> getUserInfo(@PathVariable Long id) {
        for (User user : users) {
            if (user.getId().equals(id)) {
                return Result.success(user);
            }
        }
        return Result.error("用户不存在");
    }

    @GetMapping("/users")
    public Result<List<User>> getAllUsers() {
        return Result.success(users);
    }
}