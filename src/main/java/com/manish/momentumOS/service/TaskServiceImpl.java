package com.manish.momentumOS.service;

import com.manish.momentumOS.config.TaskStatus;
import com.manish.momentumOS.dto.request.TaskRequest;
import com.manish.momentumOS.dto.response.TaskResponse;
import com.manish.momentumOS.entity.CategoryEntity;
import com.manish.momentumOS.entity.TaskEntity;
import com.manish.momentumOS.exception.ResourceNotFoundException;
import com.manish.momentumOS.mapper.TaskMapper;
import com.manish.momentumOS.repository.CategoryRepository;
import com.manish.momentumOS.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class TaskServiceImpl implements  TaskService{

    private final TaskRepository taskRepository;
    private final CategoryRepository categoryRepository;
    private final TaskMapper taskMapper;

    @Override
    public TaskResponse createTask(TaskRequest request) {
        CategoryEntity category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category not found."));

        log.info("creating  task with title : {}",request.getTitle());

        TaskEntity task = taskMapper.toEntity(request);

        task.setCategory(category);

        TaskEntity savedTask = taskRepository.save(task);

        log.info("Task created successfully with ID: {}",savedTask.getId());

        return taskMapper.toResponse(savedTask);
    }

    @Override
    public TaskResponse updateTask(Long id, TaskRequest request) {
        System.out.println("In service ");
        System.out.println(request.getCategoryId());
        CategoryEntity category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category not found."));

        log.info("updating  task with ID: {} , Title : {}",id,request.getTitle());
        System.out.println("In service after log");
        TaskEntity task = taskRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Task not found"));

        taskMapper.updateEntity(request,task);

        task.setCategory(category);
        TaskEntity updatedTask = taskRepository.save(task);
        log.info("task updated successfully");

        return taskMapper.toResponse(updatedTask);
    }

    @Override
    public void deleteTask(Long id) {

        log.info("deleting  task with ID : {}",id);

        TaskEntity task = taskRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Task not found"));

        taskRepository.delete(task);

        log.info("Task deleted successfully");
    }

    @Override
    public TaskResponse getTaskById(Long id) {
        log.info("fetching  task with ID: {} ",id);
        TaskEntity task = taskRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Task not found"));
        return taskMapper.toResponse(task);
    }

    @Override
    public List<TaskResponse> getAllTask() {
        log.info("fetching  all task ");
        return taskRepository.findAll()
                .stream()
                .map(taskMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<TaskResponse> getTodayTask() {

        log.info("Fetching today's tasks");
        return taskRepository.findByDueDate(LocalDate.now())
                .stream()
                .map(taskMapper::toResponse)
                .toList();
    }

    @Override
    public List<TaskResponse> getTomorrowTask() {

        log.info("Fetching tommorow tasks");
        return taskRepository.findByDueDate(LocalDate.now().plusDays(1))
                .stream()
                .map(taskMapper::toResponse)
                .toList();
    }

    @Override
    public List<TaskResponse> getYesterdayTask() {

        log.info("Fetching yesterday tasks");
        return taskRepository.findByDueDateAndStatusNot(LocalDate.now().minusDays(1), TaskStatus.DONE)
                .stream()
                .map(taskMapper::toResponse)
                .toList();
    }

    @Override
    public TaskResponse markTaskAsCompleted(Long id) {

        log.info("Marking task as completed. ID: {}", id);
        TaskEntity task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Task not found."));
        task.setStatus(TaskStatus.DONE);
        TaskEntity updatedTask= taskRepository.save(task);
        return taskMapper.toResponse(updatedTask);
    }
}
