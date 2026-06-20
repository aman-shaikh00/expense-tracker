package com.expensetracker.repository;

import com.expensetracker.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.math.BigDecimal;

public interface ExpenseRepository
        extends JpaRepository<Expense, Long> {

    @Query("""
           SELECT COALESCE(SUM(e.amount),0)
           FROM Expense e
           """)
    BigDecimal getTotalExpenses();
    @Query("""
       SELECT e.category,
              SUM(e.amount)
       FROM Expense e
       GROUP BY e.category
       """)
    List<Object[]> getCategoryReport();
}