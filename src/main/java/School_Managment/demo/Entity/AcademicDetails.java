package School_Managment.demo.Entity;

import School_Managment.demo.Enum.Grade;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "academic_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AcademicDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private Grade applyingForGrade;

    private String previousSchool;

    private Float gpa;

    private String guardianFullName;

    private String guardianPhone;

    private String guardianEmail;
}
