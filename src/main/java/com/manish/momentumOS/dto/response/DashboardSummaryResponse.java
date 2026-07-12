package com.manish.momentumOS.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardSummaryResponse {

    private long todayTasks;
    private long completedToday;
    private long pendingToday;

    private long tomorrowTasks;
    private long yesterdayMissedTasks;
    private double completionPercentage;
}
