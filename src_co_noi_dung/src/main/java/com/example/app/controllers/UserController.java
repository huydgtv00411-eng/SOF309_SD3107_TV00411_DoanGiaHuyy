package com.example.app.controllers;

/**
 * Controller mẫu để minh họa kiểm thử dữ liệu biểu mẫu.
 * Khi làm trên project thật, thay bằng Controller hiện có của bạn.
 */
public class UserController {

    public boolean isValidName(String name) {
        return name != null && name.trim().length() >= 2;
    }

    public boolean isValidPhone(String phone) {
        return phone != null && phone.matches("0[0-9]{9}");
    }

    public boolean isValidForm(String name, String phone) {
        return isValidName(name) && isValidPhone(phone);
    }
}
