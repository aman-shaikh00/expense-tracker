package com.expensetracker.controller;

import com.expensetracker.dto.MonthlyReportResponse;
import com.expensetracker.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ExpenseService expenseService;

    @GetMapping("/monthly")
    public MonthlyReportResponse getMonthlyReport() {

        return expenseService.getMonthlyReport();
    }
    @GetMapping("/category")
    public Map<String, BigDecimal>
    getCategoryReport() {

        return expenseService
                .getCategoryReport();
    }
}