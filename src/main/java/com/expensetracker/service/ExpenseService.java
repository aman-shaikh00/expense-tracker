package com.expensetracker.service;
import java.util.List;
import java.util.stream.Collectors;
import com.expensetracker.dto.ExpenseRequest;
import com.expensetracker.dto.ExpenseResponse;
import com.expensetracker.entity.Expense;
import com.expensetracker.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.expensetracker.exception.ResourceNotFoundException;
import com.expensetracker.dto.MonthlyReportResponse;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseResponse createExpense(
            ExpenseRequest request) {

        Expense expense = Expense.builder()
                .title(request.getTitle())
                .amount(request.getAmount())
                .category(request.getCategory())
                .expenseDate(request.getExpenseDate())
                .createdAt(LocalDateTime.now())
                .build();

        Expense saved =
                expenseRepository.save(expense);

        return ExpenseResponse.builder()
                .id(saved.getId())
                .title(saved.getTitle())
                .amount(saved.getAmount())
                .category(saved.getCategory())
                .expenseDate(saved.getExpenseDate())
                .build();
    }
    public List<ExpenseResponse> getAllExpenses() {

        return expenseRepository.findAll()
                .stream()
                .map(expense -> ExpenseResponse.builder()
                        .id(expense.getId())
                        .title(expense.getTitle())
                        .amount(expense.getAmount())
                        .category(expense.getCategory())
                        .expenseDate(expense.getExpenseDate())
                        .build())
                .collect(Collectors.toList());
    }
    public ExpenseResponse getExpenseById(Long id) {

        Expense expense =
                expenseRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Expense not found"
                                ));

        return ExpenseResponse.builder()
                .id(expense.getId())
                .title(expense.getTitle())
                .amount(expense.getAmount())
                .category(expense.getCategory())
                .expenseDate(expense.getExpenseDate())
                .build();
    }
    public ExpenseResponse updateExpense(
            Long id,
            ExpenseRequest request) {

        Expense expense =
                expenseRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Expense not found"
                                ));

        expense.setTitle(request.getTitle());
        expense.setAmount(request.getAmount());
        expense.setCategory(request.getCategory());
        expense.setExpenseDate(request.getExpenseDate());

        Expense updated =
                expenseRepository.save(expense);

        return ExpenseResponse.builder()
                .id(updated.getId())
                .title(updated.getTitle())
                .amount(updated.getAmount())
                .category(updated.getCategory())
                .expenseDate(updated.getExpenseDate())
                .build();
    }
    public void deleteExpense(Long id) {

        Expense expense =
                expenseRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Expense not found"
                                ));

        expenseRepository.delete(expense);
    }
    public MonthlyReportResponse getMonthlyReport() {

        return MonthlyReportResponse.builder()
                .totalAmount(
                        expenseRepository.getTotalExpenses()
                )
                .build();
    }
    public Map<String, BigDecimal>
    getCategoryReport() {

        Map<String, BigDecimal> report =
                new HashMap<>();

        for (Object[] row :
                expenseRepository.getCategoryReport()) {

            report.put(
                    row[0].toString(),
                    (BigDecimal) row[1]
            );
        }

        return report;
    }
}