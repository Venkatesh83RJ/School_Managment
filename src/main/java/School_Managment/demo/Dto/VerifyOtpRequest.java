package School_Managment.demo.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class VerifyOtpRequest {

    @NotBlank
    private String verificationToken;

    @NotBlank(message = "OTP is required")
    private String otp;

}
