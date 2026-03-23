package com.hospital.config;

import com.hospital.model.User;
import com.hospital.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DatabaseInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword("admin123");
            admin.setRole("ADMIN");
            userRepository.save(admin);

            User receptionist = new User();
            receptionist.setUsername("receptionist");
            receptionist.setPassword("receptionist123");
            receptionist.setRole("RECEPTIONIST");
            userRepository.save(receptionist);
            
            System.out.println("Default users created: admin/admin123, receptionist/receptionist123");
        }
    }
}
