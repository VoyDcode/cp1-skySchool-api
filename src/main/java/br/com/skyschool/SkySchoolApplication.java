package br.com.skyschool;

import br.com.skyschool.model.User;
import br.com.skyschool.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class SkySchoolApplication {

	public static void main(String[] args) {
		SpringApplication.run(SkySchoolApplication.class, args);
	}

	@Bean
	CommandLineRunner initDatabase(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		return args -> {
			userRepository.findByUsername("admin").ifPresentOrElse(user -> {
				user.setPassword(passwordEncoder.encode("admin"));
				userRepository.save(user);
			}, () -> {
				User newUser = new User();
				newUser.setUsername("admin");
				newUser.setPassword(passwordEncoder.encode("admin"));
				newUser.setRole("ADMIN");
				userRepository.save(newUser);
			});
		};
	}
}
