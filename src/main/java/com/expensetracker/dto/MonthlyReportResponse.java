package com.expensetracker.dto;

import lombok.*;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MonthlyReportResponse {

    private BigDecimal totalAmount;
}