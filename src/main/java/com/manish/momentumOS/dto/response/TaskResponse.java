package com.manish.momentumOS.dto.response;

import com.manish.momentumOS.config.TaskPriority;
import com.manish.momentumOS.config.TaskStatus;
import com.manish.momentumOS.entity.CategoryEntity;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Builder
public class TaskResponse {

    private Long id;
    private String title;
    private String description;
    private Long categoryId;
    private String categoryName;
    private TaskPriority priority;
    private TaskStatus status ;
    private LocalDate dueDate;
    private BigDecimal estimatedHours;
    private BigDecimal actualHours;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
