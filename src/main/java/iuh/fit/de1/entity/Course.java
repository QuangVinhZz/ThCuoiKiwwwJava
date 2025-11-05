package iuh.fit.de1.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên lớp không được để trống")
    private String className;

    @NotBlank(message = "Môn học không được để trống")
    private String subject;

    @Min(value = 1, message = "Số học viên phải lớn hơn 0")
    @Max(value = 100, message = "Số học viên tối đa là 100")
    private Integer noOfStudents;

    @FutureOrPresent(message = "Ngày bắt đầu phải là hôm nay hoặc tương lai")
    private LocalDate startDate;

    @Future(message = "Ngày kết thúc phải ở tương lai")
    private LocalDate endDate;

    private Boolean isOpen = false;
}

