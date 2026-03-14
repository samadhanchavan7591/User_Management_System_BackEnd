package UserManagements.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import UserManagements.Entity.Task;
import UserManagements.Entity.User;
import UserManagements.Repository.TaskRepository;
import UserManagements.Repository.UserRepo;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepo userRepository;

    public Task assignTask(Long userId, String description) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Task task = new Task();
        task.setDescription(description);
        task.setAssignedUser(user);

        return taskRepository.save(task);
    }

    public List<Task> getTasksForUser(Long userId) {
        return taskRepository.findByAssignedUserId(userId);
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
}

