package com.manish.momentumOS.dto.response;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryStatisticsResponse {

    private  Long categoryId;
    private String categoryName;
    private Long totalTasks;
}
