package com.manish.momentumOS.dto.request;

import com.manish.momentumOS.enums.TaskPriority;
import com.manish.momentumOS.enums.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class TaskRequest {

    @NotBlank(message = "Title is required")
    @Size(max = 150 , message = "Task title cannot exceed 150 characters")
    private String title ;


    private String description;

    @NotNull(message = "Category is required")
    private Long categoryId;


    private TaskPriority priority;


    private TaskStatus status = TaskStatus.TODO;


    private LocalDate dueDate;


    private BigDecimal estimatedHours;


    private BigDecimal actualHours;


    private String notes;
}
