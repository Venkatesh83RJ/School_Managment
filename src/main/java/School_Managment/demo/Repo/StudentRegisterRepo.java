package School_Managment.demo.Repo;

import School_Managment.demo.Entity.StudentRegisterEntity;
import School_Managment.demo.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRegisterRepo extends JpaRepository<StudentRegisterEntity,Long> {

    Optional<StudentRegisterEntity> findByStudentId(String studentId);


    Optional<StudentRegisterEntity> findByPhone(String phone);
}
