package School_Managment.demo.Dto;

import School_Managment.demo.Enum.Grade;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AcademicDetailsRequest {

    @NotNull(message = "Applying grade is required")
    private Grade applyingForGrade;

    private String previousSchool;

    @NotNull(message = "gpa is required")
    private Float gpa;

    @NotBlank(message = "Guardian name is required")
    private String guardianFullName;

    @NotBlank(message = "Guardian phone is required")
    private String guardianPhone;

    @Email(message = "Invalid guardian email")
    private String guardianEmail;
}
