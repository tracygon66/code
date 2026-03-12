package com.example.demo15.exception;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@ControllerAdvice
public class GlobalExceptionHandler {

    // Xử lý tất cả các lỗi không tìm thấy dữ liệu (ví dụ: ID khách hàng không tồn tại)
    @ExceptionHandler(EntityNotFoundException.class)
    public String handleNotFound(EntityNotFoundException ex, RedirectAttributes redirect) {
        redirect.addFlashAttribute("error", "Data Not Found!");
        return "redirect:/customers";
    }

    // Xử lý tất cả các lỗi hệ thống khác
    @ExceptionHandler(Exception.class)
    public String handleGeneralException(Exception ex, RedirectAttributes redirect) {
        ex.printStackTrace(); // Log lỗi ra console để debug
        redirect.addFlashAttribute("error", "Error: " + ex.getMessage());
        return "redirect:/customers";
    }
}
