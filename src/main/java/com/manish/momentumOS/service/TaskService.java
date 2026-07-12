package com.manish.momentumOS.service;

import com.manish.momentumOS.dto.request.TaskRequest;
import com.manish.momentumOS.dto.response.TaskResponse;

import java.util.List;

public interface TaskService {
    TaskResponse createTask(TaskRequest request);
    TaskResponse updateTask(Long id , TaskRequest request);
    void         deleteTask(Long id);
    TaskResponse getTaskById(Long id);
    List<TaskResponse>  getAllTask();

    //Dashboard
    List<TaskResponse> getTodayTask();

    List<TaskResponse> getTomorrowTask();

    List<TaskResponse> getYesterdayTask();

    //status
    TaskResponse markTaskAsCompleted(Long id);
}
