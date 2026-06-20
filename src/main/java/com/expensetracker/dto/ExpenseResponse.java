package com.expensetracker.dto;

import com.expensetracker.entity.Category;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ExpenseResponse {

    private Long id;

    private String title;

    private BigDecimal amount;

    private Category category;

    private LocalDate expenseDate;
}