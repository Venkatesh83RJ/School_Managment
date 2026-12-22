package School_Managment.demo.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendPasswordResetEmail(
            String email,
            String resetLink){

        SimpleMailMessage message =
                new SimpleMailMessage();

        message.setTo(email);

        message.setSubject("Reset Password");

        message.setText(
                "Click below link to reset password:\n\n"
                        + resetLink);

        mailSender.send(message);

    }

}
