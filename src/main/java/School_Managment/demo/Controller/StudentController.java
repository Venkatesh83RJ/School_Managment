package School_Managment.demo.Controller;

import School_Managment.demo.Dto.SendOtpRequest;
import School_Managment.demo.Dto.StudentDetialsDto;
import School_Managment.demo.Dto.StudentPasswordResetDto;
import School_Managment.demo.Dto.VerifyOtpRequest;
import School_Managment.demo.Response.ApiResponse;
import School_Managment.demo.Service.Student_service;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {


    private Student_service studentService;


    public StudentController(Student_service studentService) {
        this.studentService = studentService;
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getStudentById(@PathVariable Integer id) {



        ApiResponse response = studentService.getStudentById(id);

        return ResponseEntity.ok(response);
    }

    /**
     * Creates a new student.
     *
     * @param request Student details.
     * @return Success response with created student details.
     */
    @PostMapping("/save")
    public ResponseEntity<ApiResponse> saveStudent(
            @Valid @RequestBody StudentDetialsDto request) {

        ApiResponse response = studentService.saveStudent(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }



    @PostMapping("/send-otp")
    public ResponseEntity<ApiResponse> sendOtp(
            @Valid @RequestBody SendOtpRequest request) {

        return ResponseEntity.ok(
                studentService.sendOtp(request));

    }





    @PostMapping("/verify-otp")
    public ResponseEntity<ApiResponse> verifyOtp(
            @Valid @RequestBody VerifyOtpRequest request) {

        return ResponseEntity.ok(
                studentService.verifyOtp(request));

    }

    @PostMapping({"", "/reset-password"})
    public ResponseEntity<ApiResponse> resetPassword(@Valid @RequestBody StudentPasswordResetDto request) {

        return ResponseEntity.ok(studentService.studentPasswordReset(request));
    }
}
