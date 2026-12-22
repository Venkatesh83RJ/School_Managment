package School_Managment.demo.Controller;


import School_Managment.demo.Dto.*;
import School_Managment.demo.Response.ApiResponse;
import School_Managment.demo.Service.AuthService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest request, HttpServletResponse response) {

        return ResponseEntity.ok(
                authService.login(request,response));
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse>
    register(
            @Valid
            @RequestBody
            RegisterRequest request) {

        System.out.println("Password = " + request.getPassword());
        System.out.println("Confirm Password = " + request.getConfirmPassword());


        return ResponseEntity.ok(
                authService.register(request));
    }

    @PostMapping("/stureg")
    public ResponseEntity<ApiResponse> register(@Valid @RequestBody StudentRegistrationRequest request, HttpServletResponse response) {

        ApiResponse response1 = authService.student_register(request);

        return ResponseEntity.status(201).body(response1);

    }



    @PostMapping("/forgot-password")
    public ResponseEntity<ApiResponse> forgotPassword(
            @RequestBody @Valid ForgotPasswordRequest request){

        authService.forgotPassword(request);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Password reset link sent successfully"));

    }


    @PostMapping("/reset-password")
    public ResponseEntity<ApiResponse> resetPassword(
            @RequestBody @Valid ResetPasswordRequest request){

        authService.resetPassword(request);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Password changed successfully"));

    }


   @PostMapping("/student/register")
        public ResponseEntity<ApiResponse> StudentLogin(@Valid @RequestBody StudentRegisterDto request) {

        return ResponseEntity.ok(
                authService.StudentAddUser(request));
        }

        @PostMapping("/student/login")
    public ResponseEntity<ApiResponse> StudentLogin(@Valid @RequestBody StudentLoginDto request) {
        return ResponseEntity.ok(
                authService.StudentLogin(request));
        }

}