package org.example.b2ss8it210.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EmployeeController {

    @PostMapping("/hr/add-employee")
    public String saveEmployee(
            @Valid @ModelAttribute("employee") EmployeeDto employee,
            BindingResult bindingResult, // Sửa: Phải đứng sát cạnh employee
            Model model) {

        // Kiểm tra nếu có lỗi validation (như tuổi < 18)
        if (bindingResult.hasErrors()) {
            // Trả về view "employee-form" để hiển thị lỗi
            return "employee-form";
        }
        return "redirect:/hr/success";
    }
}