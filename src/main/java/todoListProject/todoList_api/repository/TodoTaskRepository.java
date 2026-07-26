package todoListProject.todoList_api.repository;

import todoListProject.todoList_api.entity.TaskStatus;
import todoListProject.todoList_api.entity.TodoTask;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.data.jpa.repository.Query;
// import org.springframework.data.repository.query.Param;

public interface TodoTaskRepository extends JpaRepository<TodoTask, Long>{
    // get Active, Cancelled, or Completed list
    List<TodoTask> findByStatus(TaskStatus status);



}
