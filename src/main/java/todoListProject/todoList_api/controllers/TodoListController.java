package todoListProject.todoList_api.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;
import todoListProject.todoList_api.service.TodoListService;
import todoListProject.todoList_api.dto.TaskUpdateRequest;
import todoListProject.todoList_api.entity.TodoTask;

@Slf4j
@RestController
@RequestMapping("/list")
public class TodoListController {

    private TodoListService service;

    public TodoListController(TodoListService service) {
        this.service = service;
    }

    @GetMapping("/active")
    public List<TodoTask> getAllActiveTodos() {
        return service.getAllActiveTodos();
    }

    @PostMapping("/addTask")
    public TodoTask addTask(@RequestBody TodoTask task) {
        return service.createTask(task);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TodoTask> patchTask(@PathVariable Long id, @RequestBody TaskUpdateRequest request){
            return ResponseEntity.ok(service.patchTask(id, request));
        }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTask(@PathVariable Long id) {
        service.deleteTask(id);
    }

}
