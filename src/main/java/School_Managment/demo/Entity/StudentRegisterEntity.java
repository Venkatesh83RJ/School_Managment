package School_Managment.demo.Entity;

import School_Managment.demo.Enum.Gender;
import School_Managment.demo.Enum.Grade;
import jakarta.persistence.*;
import lombok.*;


@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Builder

@Table(name = "student_table")
public class StudentRegisterEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String studentId;

    private String firstName;

    private String lastName;

    private String fatherName;

    private String motherName;

    private String phone;

    private String password;

    @Enumerated(EnumType.STRING)
    private Grade grades;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private String address;

    private Boolean active;
}
