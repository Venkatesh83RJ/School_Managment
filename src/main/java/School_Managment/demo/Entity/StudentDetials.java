package School_Managment.demo.Entity;

import School_Managment.demo.Enum.Grade;
import School_Managment.demo.Enum.Status;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "student_detials")
public class StudentDetials extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
private  Long Id;

    private String studentId;

private String studentName;

private Grade  grade;

private Float gpa;

private Float attendance;

private Status status;
}
