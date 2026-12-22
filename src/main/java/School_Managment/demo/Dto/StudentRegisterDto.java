package School_Managment.demo.Dto;

import School_Managment.demo.Enum.Gender;
import School_Managment.demo.Enum.Grade;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class StudentRegisterDto {

    @NotBlank(message = "student id id required")
    private String studentid;

    @NotBlank(message = "First Name is required")
    @Size(min = 2, max = 50,
            message = "First Name must be between 2 and 50 characters")
    private String firstName;

    @NotBlank(message = "Last Name is required")
    @Size(min = 2, max = 50,
            message = "Last Name must be between 2 and 50 characters")
    private String lastName;

    @NotBlank(message = "Father Name is required")
    @Size(min = 2, max = 100,
            message = "Father Name must be between 2 and 100 characters")
    private String fatherName;

    @NotBlank(message = "Mother Name is required")
    @Size(min = 2, max = 100,
            message = "Mother Name must be between 2 and 100 characters")
    private String motherName;

    @NotBlank(message = "Phone Number is required")
    @Pattern(
            regexp = "^[6-9]\\d{9}$",
            message = "Phone Number must be a valid 10-digit Indian mobile number")
    private String phone;

    @NotNull(message = "At least one Grade must be selected")
    private Grade grades;

    @NotNull(message = "Gender is required")
    private Gender gender;

    @NotBlank(message = "Address is required")
    @Size(min = 10, max = 300,
            message = "Address must be between 10 and 300 characters")
    private String address;

    @NotBlank(message = "password is required")
    private String password;

    @NotBlank(message = "confirmpassword is required")
    private String confirmPassword;

    @NotNull(message = "Active status is required")
    private Boolean active;
}
