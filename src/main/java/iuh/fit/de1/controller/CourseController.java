package iuh.fit.de1.controller;

import iuh.fit.de1.entity.Course;
import iuh.fit.de1.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;

    @GetMapping("/courses")
    public String listCourses(Model model) {
        model.addAttribute("courses", courseService.findAll());
        return "courses";
    }

    // ======= Chỉ ADMIN & TEACHER mới truy cập form =======
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @GetMapping("/teacher/new")
    public String createForm(Model model) {
        model.addAttribute("course", new Course());
        return "course-form";
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @GetMapping("/teacher/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("course", courseService.findById(id));
        return "course-form";
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @PostMapping("/teacher/save")
    public String save(@Valid @ModelAttribute("course") Course course, BindingResult result) {
        if (result.hasErrors()) return "course-form";
        courseService.save(course);
        return "redirect:/courses"; // Xong quay về danh sách
    }

    // ======= Chỉ ADMIN mới được xóa & chấp nhận mở lớp =======
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/admin/delete/{id}")
    public String delete(@PathVariable Long id) {
        courseService.deleteById(id);
        return "redirect:/courses";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/admin/approve/{id}")
    public String approve(@PathVariable Long id, RedirectAttributes ra) {
        try {
            courseService.approve(id);
            ra.addFlashAttribute("msg", "Đã chấp nhận mở lớp #" + id);
        } catch (IllegalStateException ex) {
            ra.addFlashAttribute("err", ex.getMessage());
        }
        return "redirect:/courses";
    }
}

