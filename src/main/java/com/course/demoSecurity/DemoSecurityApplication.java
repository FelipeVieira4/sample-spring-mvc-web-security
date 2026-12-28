package com.course.demoSecurity;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.course.demoSecurity.Entity.User;
import com.course.demoSecurity.repository.UserRepository;
import com.course.demoSecurity.service.UserService;

import java.util.HashSet;
import java.util.Set;

@SpringBootApplication
public class DemoSecurityApplication implements CommandLineRunner{

	private final UserRepository userRepository;
	private final UserService userService;

	public DemoSecurityApplication(UserRepository userRepository,
								   UserService userService){
		this.userRepository = userRepository;
		this.userService = userService;
	}

	public static void main(String[] args) {
		SpringApplication.run(DemoSecurityApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		userRepository.deleteAll();

		Set<String> roles = new HashSet<>();
		roles.add("Employee");

		Set<String> roles2 = new HashSet<>();
		roles2.add("Employee");
		roles2.add("Manager");

		Set<String> roles3 = new HashSet<>();
		roles3.add("Employee");
		roles3.add("Manager");
		roles3.add("Admin");

		if (userRepository.findAll().isEmpty()){
			userService.save(new User("Felipe", "SenhaAbc", true, roles));
			userService.save(new User("Jose", "abcd", true, roles2));
			userService.save(new User("SystemUser", "root", true, roles3));
		}
	}
}
