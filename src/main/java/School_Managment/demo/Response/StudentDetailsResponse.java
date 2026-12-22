package School_Managment.demo.Response;


import School_Managment.demo.Enum.Grade;
import School_Managment.demo.Enum.Status;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentDetailsResponse {

    private Integer studentId;

    private String studentName;

    private Grade grade;

    private Float gpa;

    private Float attendance;

    private Status status;
}
