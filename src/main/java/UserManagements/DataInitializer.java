package UserManagements;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import UserManagements.Repository.UserRepo;

import UserManagements.Repository.RoleRepository;
import UserManagements.Entity.User;
import UserManagements.Entity.Role;

import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private RoleRepository roleRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // 1. Ensure ROLE_ADMIN exists
        Role adminRole = roleRepo.findByName("ROLE_ADMIN")
                .orElseGet(() -> {
                    Role newRole = new Role();
                    newRole.setName("ROLE_ADMIN");
                    return roleRepo.save(newRole);
                });

        // 2. Check if the test user exists
        if (userRepo.findByEmail("admin@test.com").isEmpty()) {
            User admin = new User();
            admin.setName("Admin User");
            admin.setEmail("admin@test.com");
            
            // IMPORTANT: This encodes the password so the AuthController can read it
            admin.setPassword(passwordEncoder.encode("admin123"));
            
            admin.setRoles(Set.of(adminRole));
            userRepo.save(admin);
            
            System.out.println(">>> Test Admin User Created: admin@test.com / admin123");
        }
    }
}
