package org.example.it210_session12_bai4.controller; // Chú ý đổi lại package cho đúng với dự án của bạn nếu cần

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/")
    public String checkStatus() {
        return " Hệ thống Xét nghiệm đã khởi động thành công ";
    }

    @GetMapping("/ping")
    public String pingSystem() {
        return "Hệ thống đang hoạt động bình thường";
    }
}