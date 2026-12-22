package School_Managment.demo.Dto;

import School_Managment.demo.Enum.AdminStatus;
import School_Managment.demo.Enum.Gender;
import School_Managment.demo.Enum.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message = "firstname is required ")
    private String firstName;

    @NotBlank(message = "lastname is Required")
    private String lastName;

    @Email(message = "Email is Required")
    private String email;

    @NotBlank(message = "Password is Required")
    private String password;

    @NotBlank(message = "confirmPassword is Required")
    private String confirmPassword;

    private String role;

    private String adminStatus;


}
