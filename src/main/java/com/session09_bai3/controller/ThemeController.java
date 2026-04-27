package com.session09_bai3.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ThemeController {

    @GetMapping("/")
    public String showHomePage(
            @CookieValue(value = "theme", defaultValue = "light") String theme,
            Model model) {
        
        // Đưa cấu hình giao diện vào Model để view (Thymeleaf) sử dụng hiển thị an toàn
        model.addAttribute("theme", theme);
        return "index";
    }

    @PostMapping("/change-theme")
    public String changeTheme(
            @RequestParam("theme") String theme,
            HttpServletResponse response) {
        
        // Tạo cookie lưu cấu hình
        Cookie themeCookie = new Cookie("theme", theme);
        
        // Thiết lập thời gian sống 30 ngày (30 ngày * 24 giờ * 60 phút * 60 giây)
        themeCookie.setMaxAge(30 * 24 * 60 * 60);
        
        // Bật cờ chống XSS (Hacker không thể lấy cookie bằng document.cookie)
        themeCookie.setHttpOnly(true);
        
        // Thiết lập phạm vi áp dụng trên toàn bộ ứng dụng
        themeCookie.setPath("/");

        // Gửi cấu hình giao diện về Client
        response.addCookie(themeCookie);
        
        // Sau khi thay đổi theme, chuyển hướng về trang chủ
        return "redirect:/";
    }
}
