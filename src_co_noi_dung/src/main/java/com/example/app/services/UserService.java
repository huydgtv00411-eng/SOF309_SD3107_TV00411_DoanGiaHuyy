package com.example.app.services;

import com.example.app.models.User;

public class UserService {
    public String getDisplayName(User user) {
        if (user == null) {
            return "Không có người dùng";
        }
        return user.getName();
    }
}
