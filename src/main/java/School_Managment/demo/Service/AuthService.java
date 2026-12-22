package School_Managment.demo.Service;

import School_Managment.demo.Dto.*;
import School_Managment.demo.Entity.*;
import School_Managment.demo.Enum.AdminStatus;
import School_Managment.demo.Enum.Role;
import School_Managment.demo.Exception.UnauthorizedException;
import School_Managment.demo.Repo.PasswordResetTokenRepo;
import School_Managment.demo.Repo.StudentRegisterRepo;
import School_Managment.demo.Repo.StudentRepo;
import School_Managment.demo.Repo.UserRepo;
import School_Managment.demo.Response.ApiResponse;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;



import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
@Slf4j
public class AuthService {

    private final UserRepo userRepository;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;
    private final StudentRepo studentRepo;
    private final PasswordResetTokenRepo passwordResetTokenRepo;
    private final EmailService emailService;
    private final PasswordEncoder passwordEncoder;
    private final StudentRegisterRepo studentRegisterRepo;


    private final AuthenticationManager authenticationManager;

   public AuthService(UserRepo userRepository, PasswordEncoder encoder, JwtService jwtService, AuthenticationManager authenticationManager,StudentRepo studentRepo, PasswordResetTokenRepo passwordResetTokenRepo, EmailService emailService, PasswordEncoder passwordEncoder,StudentRegisterRepo studentRegisterRepo) {
       this.authenticationManager = authenticationManager;
       this.studentRegisterRepo = studentRegisterRepo;
       this.studentRepo = studentRepo;
       this.passwordEncoder = passwordEncoder;
       this.passwordResetTokenRepo = passwordResetTokenRepo;
       this.userRepository = userRepository;
       this.encoder = encoder;
       this.emailService = emailService;
       this.jwtService = jwtService;
   }

    @Transactional
    public LoginResponse login(
            LoginRequest request,
            HttpServletResponse response) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getEmail(),
                                request.getPassword()));

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(
                        () -> new RuntimeException("User not found"));

        String accessToken =
                jwtService.generateAccessToken(
                        user.getEmail());

        String refreshToken =
                jwtService.generateRefreshToken(
                        user.getEmail());

        /*refreshRepo.deleteByUser(user);

        RefreshToken token = new RefreshToken();

        token.setToken(refreshToken);
        token.setUser(user);
        token.setExpiryDate(
                LocalDateTime.now().plusDays(7));

        refreshRepo.save(token);*/

        User user1 = new User();

        Cookie accessCookie =
                new Cookie("access_token", accessToken);

        accessCookie.setHttpOnly(true);
        accessCookie.setSecure(true);
        accessCookie.setPath("/");
        accessCookie.setMaxAge(15 * 60);

        response.addCookie(accessCookie);

        Cookie refreshCookie =
                new Cookie("refresh_token", refreshToken);

        refreshCookie.setHttpOnly(true);
        refreshCookie.setSecure(true);
        refreshCookie.setPath("/");
        refreshCookie.setMaxAge(
                7 * 24 * 60 * 60);

        response.addCookie(refreshCookie);

        return LoginResponse.builder()
                .message("Login Successful")
                .email(request.getEmail())
                .role(user.getRole().name())
                .build();
    }

    public RegisterResponse  register( RegisterRequest registerRequest){

        if (userRepository
                .findByEmail(registerRequest.getEmail())
                .isPresent()) {

           // log.error("Email already exists");

            throw new RuntimeException(
                    "Email already exists");
        }

        if (!registerRequest.getPassword().equals(registerRequest.getConfirmPassword())) {
            throw new RuntimeException("Passwords do not match");
        }

        User user = User.builder()
                .firstName(registerRequest.getFirstName())
                .lastName(registerRequest.getLastName())
                .email(registerRequest.getEmail())
                .role(Role.valueOf(registerRequest.getRole().toUpperCase()))
                .password(encoder.encode(registerRequest.getPassword()))
                .status(AdminStatus.valueOf(registerRequest.getAdminStatus().toUpperCase()))
                .build();

        User savedUser = userRepository.save(user);

        return RegisterResponse.builder()
                .firstName(savedUser.getFirstName())
                .lastName(savedUser.getLastName())
                .email(savedUser.getEmail())
                .message("user register successfully")
                .build();



    }

    /**
     *  Registers a new student into the system.

     * Registers a new student by validating the request,
     * encrypting the password, saving the student details,
     * and returning a success response.
     */



    public ApiResponse student_register(StudentRegistrationRequest  Request) {

        if (Request.getEmail() == null || Request.getPhone() == null) {
            log.error("Invalid email or phone number");
            return  ApiResponse.builder().message("Invalid email or phone number").build();
        } else {
            Student_Info student =
                    Student_Info.builder()
                            .firstName(Request.getFirstName())
                            .lastName(Request.getLastName())
                            .email(Request.getEmail())
                            .phone(Request.getPhone())
                            .address(Request.getAddress())
                            .gender(Request.getGender())
                            .dateOfBirth(Request.getDateOfBirth())
                            .academicDetails(
                                    AcademicDetails.builder()
                                            .applyingForGrade(
                                                    Request.getAcademicDetails()
                                                            .getApplyingForGrade())
                                            .previousSchool(
                                                    Request.getAcademicDetails()
                                                            .getPreviousSchool())
                                            .guardianFullName(
                                                    Request.getAcademicDetails()
                                                            .getGuardianFullName())
                                            .guardianPhone(
                                                    Request.getAcademicDetails()
                                                            .getGuardianPhone())
                                            .gpa(Request.getAcademicDetails().getGpa())
                                            .guardianEmail(
                                                    Request.getAcademicDetails()
                                                            .getGuardianEmail())
                                            .build())
                            .reason(Request.getReason())

                            .termsAccepted(
                                    Request.getTermsAccepted())
                            .build();

            studentRepo.save(student);


            return ApiResponse.builder()
                    .statusCode(201)
                    .status("SUCCESS")
                    .message(
                            "Student Registered Successfully")
                    .data(student)
                    .timestamp(LocalDateTime.now())
                    .build();
        }
    }



    @Transactional
    public void forgotPassword(ForgotPasswordRequest request){

        log.info("Forgot Password Request called ");

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

       // passwordResetTokenRepo.deleteByUser(user);
        PasswordResetToken resetToken =
                passwordResetTokenRepo.findByUser(user)
                        .orElse(new PasswordResetToken());

        resetToken.setUser(user);
        resetToken.setToken(UUID.randomUUID().toString());
        resetToken.setExpiryDate(LocalDateTime.now().plusMinutes(15));
        resetToken.setUsed(false);

        passwordResetTokenRepo.save(resetToken);

        String link =
                "http://localhost:9090/api/auth/reset-password?token=" +
                        resetToken.getToken();

        emailService.sendPasswordResetEmail(
                user.getEmail(),
                link);

    }




    @Transactional
    public void resetPassword(ResetPasswordRequest request){

        PasswordResetToken token =
                passwordResetTokenRepo
                        .findByToken(request.getToken())
                        .orElseThrow(() ->
                                new RuntimeException("Invalid Token"));

        if(token.isUsed()){

            throw new RuntimeException("Token already used");

        }

        if(token.getExpiryDate().isBefore(LocalDateTime.now())){

            throw new RuntimeException("Token Expired");

        }

        User user = token.getUser();

        user.setPassword(
                passwordEncoder.encode(
                        request.getNewPassword()));

        userRepository.save(user);

        token.setUsed(true);

        passwordResetTokenRepo.save(token);

    }

public ApiResponse StudentAddUser(StudentRegisterDto  studentRegisterDto){

        if (!studentRegisterDto.getPassword().equals(studentRegisterDto.getConfirmPassword())) {
            return  ApiResponse.builder().message("password and confirmpassword doesn't match").build();
        }
    if ( studentRegisterDto.getPhone() == null) {
        log.error("Invalid email or phone number");
        return  ApiResponse.builder().message("Invalid email or phone number").build();
    }else{

        StudentRegisterEntity studentRegisterEntity = StudentRegisterEntity.builder()
                .studentId(studentRegisterDto.getStudentid())

                .firstName(studentRegisterDto.getFirstName())
                .lastName(studentRegisterDto.getLastName())
                .fatherName(studentRegisterDto.getFatherName())
                .motherName(studentRegisterDto.getMotherName())
                .gender(studentRegisterDto.getGender())
                .phone(studentRegisterDto.getPhone())
                .password(passwordEncoder.encode(studentRegisterDto.getPassword()))
                .grades(studentRegisterDto.getGrades())
                .address(studentRegisterDto.getAddress())
                .active(studentRegisterDto.getActive())
                .build();

        studentRegisterRepo.save(studentRegisterEntity);

        return ApiResponse.builder()
                .statusCode(200)
                .status("SUCCESS")
                .timestamp(LocalDateTime.now())
                .message("Student Registered Successfully")
                .data(studentRegisterEntity)
                .build();

    }

}

public ApiResponse StudentLogin(StudentLoginDto studentLoginDto){

        if (studentLoginDto == null){
            throw new UnauthorizedException("Invalid student id or password");
        }

    String studentId = studentLoginDto.getStudentid().trim();

    StudentRegisterEntity studentRegisterEntity = studentRegisterRepo
            .findByStudentId(studentId)
            .orElseThrow(
                    () -> new UnauthorizedException("Invalid student id or password"));

    if (Boolean.FALSE.equals(studentRegisterEntity.getActive())) {
        throw new UnauthorizedException("Student account is inactive");
    }

    if (studentRegisterEntity.getPassword() == null ||
            !passwordEncoder.matches(
                    studentLoginDto.getPassword(),
                    studentRegisterEntity.getPassword())) {

        throw new UnauthorizedException("Invalid student id or password");
    }

    log.info("Student Id : {}", studentId);


    String accessToken =
            jwtService.generateAccessToken(
                    studentId);

    String refreshToken =
            jwtService.generateRefreshToken(
                    studentId);

    Map<String, String> data = new HashMap<>();
    data.put("accessToken", accessToken);
    data.put("refreshToken", refreshToken);

    return ApiResponse.builder()
            .timestamp(LocalDateTime.now())
            .statusCode(200)
            .message("Student Login Successfully")
            .status("SUCCESS")
            .data(data)
            .build();

}
}
