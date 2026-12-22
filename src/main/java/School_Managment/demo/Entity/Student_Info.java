package School_Managment.demo.Entity;

import School_Managment.demo.Enum.Gender;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;


@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "student_info")
public class Student_Info extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false, unique = true)
    private String email;

    private String address;

    private String phone;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private LocalDate dateOfBirth;

    @OneToOne(
            cascade = CascadeType.ALL)
    @JoinColumn(
            name = "academic_details_id")
    private AcademicDetails academicDetails;

    private String reason;

    private Boolean termsAccepted;

}
