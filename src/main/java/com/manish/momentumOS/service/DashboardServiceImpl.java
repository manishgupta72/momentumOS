package com.manish.momentumOS.service;

import com.manish.momentumOS.enums.TaskStatus;
import com.manish.momentumOS.dto.response.CategoryStatisticsResponse;
import com.manish.momentumOS.dto.response.DashboardSummaryResponse;
import com.manish.momentumOS.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class DashboardServiceImpl implements DashboardService{
        private final TaskRepository taskRepository;

    @Override
    public DashboardSummaryResponse getDashboardSummary() {

        log.info("Fetching dashboard summary");

        LocalDate today = LocalDate.now();

        LocalDate tomorrow = today.plusDays(1);

        LocalDate yesterday = today.minusDays(1);

        long todayTasks= taskRepository.countByDueDate(today);
        long completedToday = taskRepository.countByDueDateAndStatus(today, TaskStatus.DONE);
        long pendingToday = taskRepository.countByDueDateAndStatusNot(today,TaskStatus.DONE);
        long tomorrowTask = taskRepository.countByDueDate(tomorrow);
        long yesterdayPending = taskRepository.countByDueDateAndStatusNot(yesterday,TaskStatus.DONE);

        double completionPercentage = 0;

        if(todayTasks>0)
        {
            completionPercentage=(completedToday*100.0)/todayTasks;
        }


        return  DashboardSummaryResponse.builder()
                .todayTasks(todayTasks)
                .pendingToday(pendingToday)
                .completedToday(completedToday)
                .yesterdayMissedTasks(yesterdayPending)
                .tomorrowTasks(todayTasks)
                .completionPercentage(Math.round(completionPercentage*100.0)/100.0)
                .build();

    }

    @Override
    public List<CategoryStatisticsResponse> getCategoryStatistics() {

        log.info("fetching category wise statistics");
        return taskRepository.getCategoryStatistics();
    }
}
