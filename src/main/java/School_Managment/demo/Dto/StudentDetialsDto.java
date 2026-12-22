package School_Managment.demo.Dto;

import School_Managment.demo.Enum.Grade;
import School_Managment.demo.Enum.Status;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentDetialsDto {

    @NotBlank(message = "id is required")
    private String id;

    @NotBlank(message = "Student name is required")
    private String studentName;

    @NotNull(message = "Grade is required")
    private Grade grade;

    @NotNull(message = "GPA is required")
    @DecimalMin(value = "0.0", message = "GPA must be greater than or equal to 0")
    @DecimalMax(value = "10.0", message = "GPA must be less than or equal to 10")
    private Float gpa;

    @NotNull(message = "Attendance is required")
    @DecimalMin(value = "0.0", message = "Attendance must be greater than or equal to 0")
    @DecimalMax(value = "100.0", message = "Attendance must be less than or equal to 100")
    private Float attendance;

    @NotNull(message = "Status is required")
    private Status status;
}
