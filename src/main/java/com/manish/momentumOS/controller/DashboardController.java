package com.manish.momentumOS.controller;

import com.manish.momentumOS.constants.ApiConstant;
import com.manish.momentumOS.dto.response.CategoryStatisticsResponse;
import com.manish.momentumOS.dto.response.DashboardSummaryResponse;
import com.manish.momentumOS.dto.response.ApiResponse;
import com.manish.momentumOS.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(ApiConstant.DASHBOARD)
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping
    public ResponseEntity<ApiResponse<DashboardSummaryResponse>> getDashboardSummary() {

        DashboardSummaryResponse response = dashboardService.getDashboardSummary();

        ApiResponse<DashboardSummaryResponse> apiResponse = ApiResponse.<DashboardSummaryResponse>builder()
                .success(true)
                .message("Dashboard fetched successfully")
                .data(response)
                .build();

        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("/category-wise")
    public ResponseEntity<ApiResponse<List<CategoryStatisticsResponse>>> getCategoryStatistics(){

        List<CategoryStatisticsResponse> response = dashboardService.getCategoryStatistics();

        ApiResponse<List<CategoryStatisticsResponse>> apiResponse = ApiResponse.<List<CategoryStatisticsResponse>>builder()
                .success(true)
                .message("Fetched category wise statistics")
                .data(response)
                .build();

        return ResponseEntity.ok(apiResponse);
    }

}