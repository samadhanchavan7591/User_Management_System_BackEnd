package UserManagements.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import UserManagements.Entity.User;

import java.util.Optional;
@Repository
public interface UserRepo extends JpaRepository<User, Long> {
	Optional<User> findByName(String name);

	//User findByEmails(String name);
	Optional<User>findByEmail(String email);
}

