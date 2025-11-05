package iuh.fit.de1.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AdminController {

    // Hiển thị họ tên + MSSV tĩnh (đúng yêu cầu bài)
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public String admin(Model model) {
        model.addAttribute("fullName", "Lê Nguyễn Quang Vinh");
        model.addAttribute("studentId", "22717161");
        return "admin";
    }



}
