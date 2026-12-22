package School_Managment.demo.Dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class StudentLoginDto {

    @NotBlank(message = "student id required")
    @JsonAlias("studentId")
    private String studentid;

    @NotBlank(message = "password is required")
    private String password;
}
