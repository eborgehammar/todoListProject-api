package todoListProject.todoList_api.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
import todoListProject.todoList_api.entity.TaskStatus;

@Data
public class TaskUpdateRequest {
    private String title;
    private String description;
    private LocalDate startDate;
    private LocalDate goalEndDate;
    private LocalDate completionDate;
    private TaskStatus status;
    private LocalDateTime archivedAt;
    private String comments;
}
