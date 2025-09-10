package com.example.controller;

import com.example.model.User;
import com.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Controller
@RequestMapping("/profile")
public class ProfileController {

    @Autowired
    private UserService userService;

    // Đường dẫn thư mục để lưu ảnh upload
    private final String uploadDir = "uploads/";

    // Hiển thị form profile
    @GetMapping
    public String showProfile(Model model) {
        // Giả sử ở đây chỉ có 1 user login, id=1
        User user = userService.getUserById(1L);
        model.addAttribute("user", user);
        return "profile"; // profile.jsp
    }

    // Xử lý update profile
    @PostMapping("/update")
    public String updateProfile(@RequestParam("fullname") String fullname,
                                @RequestParam("phone") String phone,
                                @RequestParam("image") MultipartFile image,
                                Model model) {

        // Giả sử user login có id=1
        User user = userService.getUserById(1L);
        user.setFullname(fullname);
        user.setPhone(phone);

        // Nếu có upload ảnh
        if (!image.isEmpty()) {
            try {
                // Tạo thư mục nếu chưa có
                File dir = new File(uploadDir);
                if (!dir.exists()) dir.mkdirs();

                // Lưu file với tên gốc
                String filePath = uploadDir + image.getOriginalFilename();
                File dest = new File(filePath);
                image.transferTo(dest);

                // Lưu đường dẫn ảnh vào DB
                user.setImagePath(filePath);
            } catch (IOException e) {
                e.printStackTrace();
                model.addAttribute("error", "Upload ảnh thất bại!");
                return "profile";
            }
        }

        // Update DB
        userService.updateUser(user);

        model.addAttribute("user", user);
        model.addAttribute("success", "Cập nhật thành công!");
        return "profile";
    }
}
