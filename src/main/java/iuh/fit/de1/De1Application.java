package iuh.fit.de1;

import iuh.fit.de1.entity.User;
import iuh.fit.de1.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class De1Application {

    public static void main(String[] args) {
        SpringApplication.run(De1Application.class, args);
    }

    @Bean
    CommandLineRunner init(UserRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new User(null, "admin", encoder.encode("123"), "ADMIN"));
                repo.save(new User(null, "teacher", encoder.encode("123"), "TEACHER"));
                repo.save(new User(null, "member", encoder.encode("123"), "MEMBER"));
            }
        };
    }
}
