package School_Managment.demo.Repo;

import School_Managment.demo.Entity.StudentRegisterEntity;
import School_Managment.demo.Entity.Student_Info;
import lombok.Data;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepo extends JpaRepository<Student_Info, Integer> {

}

