package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.sql.*;

@RestController
public class UserController {
    
    private Connection connection;
    private String unusedVariable;
    
    // Потенциальные проблемы: SQL-инъекция, NPE, неиспользуемая переменная, сложный метод 1
    @GetMapping("/user")
    public String getUserData(@RequestParam String userId) {
        String query = "SELECT * FROM users WHERE id = " + userId; // УЯЗВИМОСТЬ: SQL-инъекция
        
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            if (rs.next()) {
                String userName = rs.getString("name");
                return userName.toUpperCase(); // Потенциальный NPE, если userName = null
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return "User not found";
    }
    
    // Слишком сложная функция с множеством ответственностей
    public String processUserData(String input) {
        String result = "";
        String temp = null;
        
        if (input != null) {
            result = input.trim();
            if (result.length() > 10) {
                result = result.substring(0, 10);
            }
            // temp объявлена, но не используется
        }
        
        // Потенциальное деление на ноль
        int x = 10;
        int y = 0;
        int z = x / y; // Арифметическая ошибка
        
        return result;
    }
}
