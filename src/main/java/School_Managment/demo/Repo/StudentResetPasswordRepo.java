package School_Managment.demo.Repo;

import School_Managment.demo.Entity.StudentRegisterEntity;
import School_Managment.demo.Entity.StudentResetPasswordToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentResetPasswordRepo extends JpaRepository <StudentResetPasswordToken, Long> {


    Optional<StudentResetPasswordToken> findByToken(String token);

    Optional<StudentResetPasswordToken> findBystudent(StudentRegisterEntity studentRegisterEntity);
}
