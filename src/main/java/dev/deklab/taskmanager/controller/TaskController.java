package dev.deklab.taskmanager.controller;
import dev.deklab.taskmanager.model.Task;
import dev.deklab.taskmanager.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

	private final TaskService taskService;
	public TaskController(TaskService taskService) {
		this.taskService = taskService;
	}
	@GetMapping
	public List<Task> getAllTasks(){
		return taskService.getAlltask();	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
		return ResponseEntity.ok(taskService.getTaskById(id));
	}
	
	@PostMapping
	public ResponseEntity<Task> createTask(@RequestBody Task task){
		return ResponseEntity.ok(taskService.createTask(task));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody Task task){
		return ResponseEntity.ok(taskService.updateTask(id, task));
		
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletedTask(@PathVariable Long id) {
		taskService.deleteTask(id);
		return ResponseEntity.noContent().build();
	}
	
	
	
	
	
	
	
}

