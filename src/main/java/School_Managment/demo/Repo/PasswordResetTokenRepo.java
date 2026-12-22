package School_Managment.demo.Repo;

import School_Managment.demo.Entity.PasswordResetToken;
import School_Managment.demo.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface PasswordResetTokenRepo extends JpaRepository<PasswordResetToken,Long> {

    Optional<PasswordResetToken> findByToken(String token);

    @Transactional
    void deleteByUser(User user);

    Optional<PasswordResetToken> findByUser(User user);
}
