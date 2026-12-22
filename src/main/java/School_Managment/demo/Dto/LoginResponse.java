package School_Managment.demo.Dto;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponse {

    public LoginResponse(String message) {
        this.message = message;
    }

   // private String accessToken;

    // private String refreshToken;

    // private String tokenType;

    private String role;

    private String email;

    private String message;
}