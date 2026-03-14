package UserManagements.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import UserManagements.Entity.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<UserManagements.Entity.Task> findByAssignedUserId(Long userId);

	UserManagements.Entity.Task save(UserManagements.Entity.Task task);
}

