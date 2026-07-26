package todoListProject.todoList_api.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import todoListProject.todoList_api.repository.TodoTaskRepository;
import todoListProject.todoList_api.dto.TaskUpdateRequest;
import todoListProject.todoList_api.entity.TaskStatus;
import todoListProject.todoList_api.entity.TodoTask;
import todoListProject.todoList_api.exception.ResourceNotFoundException;

@Slf4j
@Service
public class TodoListService {

    private final TodoTaskRepository repository;

    public TodoListService(TodoTaskRepository repository) {
        this.repository = repository;
    }

    public List<TodoTask> getAllActiveTodos() {
        return repository.findByStatus(TaskStatus.ACTIVE);
    }

    public TodoTask createTask(TodoTask task) {
        task.setStartDate(LocalDate.now());
        task.setStatus(TaskStatus.ACTIVE);
        task.setCreatedAt(LocalDateTime.now());
        task.setUpdatedAt(LocalDateTime.now());
        return repository.save(task);
    }

    public TodoTask patchTask(Long id, TaskUpdateRequest request) {
        TodoTask task = repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Task not found in DB"));
        
        if(request.getTitle() != null) task.setTitle(request.getTitle());
        if(request.getDescription() != null) task.setDescription(request.getDescription());
        if(request.getStartDate() != null) task.setStartDate(request.getStartDate());
        if(request.getGoalEndDate() != null) task.setGoalEndDate(request.getGoalEndDate());
        if(request.getCompletionDate() != null) task.setCompletionDate(request.getCompletionDate());
        if(request.getStatus() != null) task.setStatus(request.getStatus());
        if(request.getArchivedAt() != null) task.setStatus(request.getStatus());
        if(request.getComments() != null) task.setComments(request.getComments());
        task.setUpdatedAt(LocalDateTime.now());

        return repository.save(task);
        
    }

    public void deleteTask(Long id) {
        // TodoTask task = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        repository.deleteById(id);
    }

}