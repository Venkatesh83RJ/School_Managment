package School_Managment.demo.Dto;

import School_Managment.demo.Enum.Gender;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class StudentRegistrationRequest {

    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @Email(message = "Invalid email address")
    @NotBlank(message = "Email is required")
    private String email;

    private String address;

    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Phone number must contain 10 digits"
    )
    private String phone;

    @NotNull(message = "Gender is required")
    private Gender gender;

    @NotNull(message = "Date of birth is required")
    private LocalDate dateOfBirth;

    @Valid
    @NotNull(message = "Academic details are required")
    private AcademicDetailsRequest academicDetails;



    private String reason;

    @AssertTrue(
            message = "Terms and conditions must be accepted"
    )
    private Boolean termsAccepted;
}
