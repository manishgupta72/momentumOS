package com.manish.momentumOS.controller;


import com.manish.momentumOS.constants.ApiConstant;
import com.manish.momentumOS.dto.request.TaskRequest;
import com.manish.momentumOS.dto.response.TaskResponse;
import com.manish.momentumOS.dto.response.ApiResponse;
import com.manish.momentumOS.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiConstant.TASK)
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
   public ResponseEntity<ApiResponse<TaskResponse>> createTask(@Valid @RequestBody TaskRequest request){
        TaskResponse response   = taskService.createTask(request);
        ApiResponse<TaskResponse> apiResponse = ApiResponse.<TaskResponse>builder()
                .success(true)
                .message("Task Created successfully")
                .data(response)
                .build();
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(apiResponse);

    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<TaskResponse>>> getAllTask(){
        List<TaskResponse> response = taskService.getAllTask();

        ApiResponse<List<TaskResponse>> apiResponse = apiResponse = ApiResponse.<List<TaskResponse>>builder()
                .success(true)
                .message("Fetched all data")
                .data(response)
                .build();

        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TaskResponse>> getTaskById(@PathVariable Long id){

        TaskResponse response = taskService.getTaskById(id);

        ApiResponse<TaskResponse> apiResponse = ApiResponse.<TaskResponse>builder()
                .success(true)
                .message("Task fetched by id")
                .data(response)
                .build();
        return ResponseEntity.ok(apiResponse);
    }
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TaskResponse>> updateTask(@PathVariable Long id , @Valid @RequestBody  TaskRequest request)
    {
        System.out.println("before update");
        TaskResponse response = taskService.updateTask(id,request);
        System.out.println("after update");

        ApiResponse<TaskResponse> apiResponse = ApiResponse.<TaskResponse>builder()
                .success(true)
                .message("Task updated successfully")
                .data(response)
                .build();
        return ResponseEntity.ok(apiResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteTask(@PathVariable Long id)
    {
        taskService.deleteTask(id);

        ApiResponse<Void> apiResponse = ApiResponse.<Void>builder()
                .success(true)
                .message("Task deleted")
                .data(null)
                .build();
        return ResponseEntity.ok(apiResponse);

    }

    @GetMapping("/today")
    public ResponseEntity<ApiResponse<List<TaskResponse>>> getTodayTask(){

        List<TaskResponse> responses = taskService.getTodayTask();

        ApiResponse<List<TaskResponse>> apiResponse = ApiResponse.<List<TaskResponse>>builder()
                .success(true)
                .message("Today's tasks fetched successfully")
                .data(responses)
                .build();

        return ResponseEntity.ok(apiResponse);
    }
    @GetMapping("/yesterday")
    public ResponseEntity<ApiResponse<List<TaskResponse>>> getYesterdayTask(){

        List<TaskResponse> responses = taskService.getYesterdayTask();

        ApiResponse<List<TaskResponse>> apiResponse = ApiResponse.<List<TaskResponse>>builder()
                .success(true)
                .message("Yesterday's tasks fetched successfully")
                .data(responses)
                .build();

        return ResponseEntity.ok(apiResponse);
    }
    @GetMapping("/tommorow")
    public ResponseEntity<ApiResponse<List<TaskResponse>>> getTommorowTasks(){

        List<TaskResponse> responses = taskService.getTomorrowTask();

        ApiResponse<List<TaskResponse>> apiResponse = ApiResponse.<List<TaskResponse>>builder()
                .success(true)
                .message("Tommorow tasks fetched successfully")
                .data(responses)
                .build();

        return ResponseEntity.ok(apiResponse);
    }

    @PutMapping("/{id}/complete")
    public ResponseEntity<ApiResponse<TaskResponse>> markTaskAsCompleted(@PathVariable Long id)
    {
        TaskResponse response = taskService.markTaskAsCompleted(id);
        ApiResponse<TaskResponse> apiResponse = ApiResponse.<TaskResponse>builder()
                .success(true)
                .message("Task marked successfully")
                .build();

        return ResponseEntity.ok(apiResponse);

    }

}
