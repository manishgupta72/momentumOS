package com.manish.momentumOS.mapper;

import com.manish.momentumOS.dto.request.TaskRequest;
import com.manish.momentumOS.dto.response.TaskResponse;
import com.manish.momentumOS.entity.CategoryEntity;
import com.manish.momentumOS.entity.TaskEntity;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {

    public TaskEntity toEntity(TaskRequest request){

        TaskEntity task =  new TaskEntity();

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setActualHours(request.getActualHours());
        task.setNotes(request.getNotes());
        task.setStatus(request.getStatus());
        task.setPriority(request.getPriority());
        task.setDueDate(request.getDueDate());
        task.setEstimatedHours(request.getEstimatedHours());

        return task;
    }

    public void updateEntity(TaskRequest request, TaskEntity task){

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setPriority(request.getPriority());
        task.setStatus(request.getStatus());
        task.setDueDate(request.getDueDate());
        task.setEstimatedHours(request.getEstimatedHours());
        task.setActualHours(request.getActualHours());
        task.setNotes(request.getNotes());
    }

    public TaskResponse toResponse(TaskEntity task){

       return TaskResponse.builder()
               .id(task.getId())
               .title(task.getTitle())
               .description(task.getDescription())
               .categoryId(task.getCategory().getId())
               .categoryName(task.getCategory().getName())
               .notes(task.getNotes())
               .status(task.getStatus())
               .priority(task.getPriority())
               .dueDate(task.getDueDate())
               .estimatedHours(task.getEstimatedHours())
               .actualHours(task.getActualHours())
               .createdAt(task.getCreatedAt())
               .updatedAt(task.getUpdatedAt())
               .build();
    }
}
