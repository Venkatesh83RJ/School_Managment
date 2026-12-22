package School_Managment.demo.Dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class LoginRequest {

    @NotBlank(message="Email is Required")
    private String email;

    @NotBlank(message = "password is Required")
    private String password;
}
