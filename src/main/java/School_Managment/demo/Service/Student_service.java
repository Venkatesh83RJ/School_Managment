package School_Managment.demo.Service;

import School_Managment.demo.Config.CacheService;
import School_Managment.demo.Config.TwilioConfig;
import School_Managment.demo.Dto.SendOtpRequest;
import School_Managment.demo.Dto.StudentDetialsDto;
import School_Managment.demo.Dto.StudentPasswordResetDto;
import School_Managment.demo.Dto.VerifyOtpRequest;
import School_Managment.demo.Entity.*;
import School_Managment.demo.Repo.StudentRegisterRepo;
import School_Managment.demo.Repo.StudentRepo;
import School_Managment.demo.Repo.StudentResetPasswordRepo;
import School_Managment.demo.Repo.StudentdetialsRepo;
import School_Managment.demo.Response.ApiResponse;
import com.twilio.rest.verify.v2.service.Verification;
import com.twilio.rest.verify.v2.service.VerificationCheck;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class Student_service {


    private StudentRepo studentRepo;
    private CacheService cacheService;
    private StudentdetialsRepo studentdetialsRepo;
    private TwilioConfig twilioConfig;
    private StudentRegisterRepo studentRegisterRepo;
    private StudentResetPasswordRepo studentResetPasswordRepo;
    private PasswordEncoder passwordEncoder;


    public Student_service(StudentRepo studentRepo, CacheService cacheService, StudentdetialsRepo studentdetialsRepo, TwilioConfig twilioConfig, StudentRegisterRepo studentRegisterRepo, StudentResetPasswordRepo studentResetPasswordRepo,PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
        this.studentResetPasswordRepo = studentResetPasswordRepo;
        this.twilioConfig = twilioConfig;
        this.studentRegisterRepo = studentRegisterRepo;
        this.studentRepo = studentRepo;
        this.studentdetialsRepo = studentdetialsRepo;
        this.cacheService = cacheService;
    }


    public ApiResponse getStudentById(Integer id) {

        String key = "student_" + id;

        Optional<Student_Info> cache = cacheService.getCache("STUDENT_CACHE", key, Student_Info.class);

        if (cache.isPresent()) {

            return ApiResponse.builder()
                    .data(cache.get())
                    .build();
        }

        Student_Info student = studentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        cacheService.saveCache(
                "STUDENT_CACHE",
                key,
                student);

        return ApiResponse.builder()
                .statusCode(200)
                .status("Success")
                .data(student)
                .timestamp(LocalDateTime.now())
                .build();
    }


    public ApiResponse saveStudent(StudentDetialsDto request) {

        log.info("Student save request received.");

        if (request.getId() == null) {

            return ApiResponse.builder()
                    .statusCode(400)
                    .status("FAILED")
                    .message("New student should not contain an id")
                    .timestamp(LocalDateTime.now())
                    .build();
        }

        StudentDetials student = StudentDetials.builder()
                .studentId(request.getId())
                .studentName(request.getStudentName())
                .grade(request.getGrade())
                .gpa(request.getGpa())
                .attendance(request.getAttendance())
                .status(request.getStatus())
                .build();

        studentdetialsRepo.save(student);

        log.info("Student created successfully. Id : {}", student.getStudentId());

        return ApiResponse.builder()
                .statusCode(201)
                .status("SUCCESS")
                .message("Student created successfully")
                .timestamp(LocalDateTime.now())
                .data(student)
                .build();
    }


    public ApiResponse sendOtp(SendOtpRequest request) {

        log.info("Send OTP request received." + request.getPhone());

        StudentRegisterEntity student = studentRegisterRepo
                .findByPhone(request.getPhone())
                .orElseThrow(() ->
                        new RuntimeException("Phone Number Not Registered"));

        StudentResetPasswordToken resetToken =
                studentResetPasswordRepo.findBystudent(student)
                        .orElse(new StudentResetPasswordToken());

        resetToken.setStudent(student);
        resetToken.setToken(UUID.randomUUID().toString());
        resetToken.setExpiryDate(LocalDateTime.now().plusMinutes(15));
        resetToken.setUsed(false);

        log.info("Reset OTP token received: {}"+ resetToken.getToken());

        studentResetPasswordRepo.save(resetToken);

        log.info("Reset OTP token saved successfully: {}");

        Verification verification = Verification.creator(
                        twilioConfig.getVerifyServiceSid(),
                        "+91" + request.getPhone(),
                        "sms")
                .create();

        String verificationToken = UUID.randomUUID().toString();


        log.info("verificationToken :{}", verificationToken);

        cacheService.saveCache(
                "OTP",
                verificationToken,
                request.getPhone()


        );
        Map<String, String> data = new HashMap<>();

        data.put("verificationToken", verificationToken);

        return ApiResponse.builder()
                .timestamp(LocalDateTime.now())
                .statusCode(200)
                .status("SUCCESS")
                .message("OTP Sent Successfully")
                .data(data)
                .build();
    }


    public ApiResponse verifyOtp(VerifyOtpRequest request) {

        log.info("Verification Token From Request : {}",
                request.getVerificationToken());

        Optional<String> phone = cacheService.getCache(
                "OTP",
                request.getVerificationToken(),
                String.class
        );

        log.info("Phone From Redis : {}", phone);

        if (phone.isEmpty()) {
            throw new RuntimeException("Verification Token Expired");
        }

        VerificationCheck verificationCheck =
                VerificationCheck.creator(
                                twilioConfig.getVerifyServiceSid())
                        .setTo("+91" + phone.get())
                        .setCode(request.getOtp())
                        .create();

        if (!"approved".equalsIgnoreCase(verificationCheck.getStatus())) {
            throw new RuntimeException("Invalid OTP");
        }

        cacheService.clearCache(
                "OTP",
                request.getVerificationToken()
        );

        StudentRegisterEntity student = studentRegisterRepo
                .findByPhone(phone.get())
                .orElseThrow(() ->
                        new RuntimeException("Phone Number Not Registered"));

        StudentResetPasswordToken resetToken = studentResetPasswordRepo
                .findBystudent(student)
                .orElseThrow(() ->
                        new RuntimeException("Reset Token Not Found"));

        Map<String, String> data = new HashMap<>();
        data.put("resetToken", resetToken.getToken());

        return ApiResponse.builder()
                .timestamp(LocalDateTime.now())
                .statusCode(200)
                .status("SUCCESS")
                .message("OTP Verified Successfully")
                .data(data)
                .build();
    }

    public ApiResponse studentPasswordReset(StudentPasswordResetDto request) {
        log.info("Student password reset request received.");

        if (!request.getNewPassword().equals(request.getConfirmNewPassword())) {
            throw new RuntimeException("Passwords do not match");
        }

        StudentResetPasswordToken token = studentResetPasswordRepo.findByToken(request.getToken()).orElseThrow(() -> new RuntimeException("Invalid Token"));

        if(token.isUsed()){

            throw new RuntimeException("Token already used");

        }

        if(token.getExpiryDate().isBefore(LocalDateTime.now())){

            throw new RuntimeException("Token Expired");

        }

        StudentRegisterEntity  student = token.getStudent();

        student.setPassword(passwordEncoder.encode(request.getNewPassword()));

        studentRegisterRepo.save(student);
        log.info("Student password reset successfully.");

        token.setUsed(true);
        studentResetPasswordRepo.save(token);

        return ApiResponse.builder()
                .timestamp(LocalDateTime.now())
                .statusCode(200)
                .status("SUCCESS")
                .message("Student Password Reset Successfully")
                .build();

    }
}
