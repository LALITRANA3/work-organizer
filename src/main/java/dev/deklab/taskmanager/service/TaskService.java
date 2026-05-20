package dev.deklab.taskmanager.service;

import dev.deklab.taskmanager.model.Task;
import dev.deklab.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaskService {
	private final TaskRepository taskRepository;
	
	public TaskService(TaskRepository taskRepository) {
		this.taskRepository = taskRepository;
		
	}
	public List<Task> getAlltask(){
		return taskRepository.findAll();
	}
	public Task getTaskById(Long id) {
		return taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
		
	}
	public Task createTask(Task task) {
		return taskRepository.save(task);
	}
	public Task updateTask(Long id, Task updatedTask) {
		Task task = getTaskById(id);
		task.setTitle(updatedTask.getTitle());
		task.setDescription(updatedTask.getDescription());
		task.setCompleted(updatedTask.isCompleted());
		return taskRepository.save(task);
	}
	public void deleteTask(Long id) {
		taskRepository.deleteById(id);
	}

}
