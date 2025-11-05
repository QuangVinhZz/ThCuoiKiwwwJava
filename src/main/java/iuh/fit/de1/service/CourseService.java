package iuh.fit.de1.service;

import iuh.fit.de1.entity.Course;
import iuh.fit.de1.repository.CourseRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {
    private final CourseRepository repo;

    public List<Course> findAll() {            // <- controller sẽ gọi hàm này
        return repo.findAll();
    }

    public Course save(Course c) {             // <- controller sẽ gọi hàm này
        return repo.save(c);
    }

    public Course findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
    }

    public void deleteById(Long id) { repo.deleteById(id); }

    @Transactional
    public void setOpen(Long id, boolean open) {
        Course c = findById(id);
        c.setIsOpen(open);
    }

    @Transactional
    public void approve(Long id) {
        Course c = repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Không tìm thấy khóa học #" + id));
        if (c.getStartDate() != null && c.getStartDate().isBefore(LocalDate.now())) {
            // Không cập nhật, ném lỗi nghiệp vụ để controller hiển thị message
            throw new IllegalStateException("Không thể chấp nhận vì ngày bắt đầu (" +
                    c.getStartDate() + ") đã qua.");
        }
        c.setIsOpen(true); // entity managed → tự flush khi commit
    }

}
