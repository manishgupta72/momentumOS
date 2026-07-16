package com.manish.momentumOS.service;

import com.manish.momentumOS.dto.response.CategoryStatisticsResponse;
import com.manish.momentumOS.dto.response.DashboardSummaryResponse;

import java.util.List;

public interface DashboardService {

    DashboardSummaryResponse getDashboardSummary();

    List<CategoryStatisticsResponse> getCategoryStatistics();
}
