package UserManagements.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import UserManagements.Entity.User;
import UserManagements.Repository.UserRepo;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
	@Autowired
    private final UserRepo userRepo;

    public UserService(UserRepo userRepository) {
        this.userRepo = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    public User getUserById(Long id) {
        return userRepo.findById(id).orElse(null);
    }

    public User saveUser(User user) {
        return userRepo.save(user);
    }

    public void deleteUser(Long id) {
        userRepo.deleteById(id);
    }

	public Optional<User> findByEmail(String name) {
		// TODO Auto-generated method stub
		return userRepo.findByEmail(name);
	}
}


