package com.manish.momentumOS.entity;

import com.manish.momentumOS.config.TaskPriority;
import com.manish.momentumOS.config.TaskStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name="task")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TaskEntity extends  BaseEntity{

    @NotBlank(message = "Title is required")
    @Size(max = 150 , message = "Task title cannot exceed 150 characters")
    @Column(length = 150,nullable = false)
    private String title ;

    @Column(length = 1000)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id",nullable = false,foreignKey = @ForeignKey(name = "fk_task_category"))
    private CategoryEntity category;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    private TaskPriority priority;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TaskStatus status = TaskStatus.TODO;

    @Column(name = "due_date")
    private LocalDate dueDate;

    @Column(name = "estimated_hours", precision = 4, scale = 2)
    private BigDecimal estimatedHours;

    @Column(name="actual_hours", precision = 4 , scale=2)
    private BigDecimal actualHours;

    @Column(length = 1000)
    private String notes;
}
