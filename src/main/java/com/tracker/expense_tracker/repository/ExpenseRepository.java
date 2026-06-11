package com.tracker.expense_tracker.repository;

import com.tracker.expense_tracker.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense,Long> {

    List<Expense> findByUserId(Long userId);

    List<Expense> findByUserIdAndCategoryId(Long userId,Long categoryId);

    List<Expense> findByUserIdAndExpenseDateBetween(
            Long usrId, LocalDate startDate, LocalDate endDate
            );

    // Custom JPQL — total by user + category
    @Query("SELECT SUM(e.amount) FROM Expense e " +
            "WHERE e.user.id = :userId " +
            "AND e.category.id = :categoryId")
    BigDecimal getTotalByUserAndCategory(@Param("userId") Long userId,@Param("categoryId") Long categoryId);

    // Custom JPQL — monthly expenses
    @Query("SELECT e FROM Expense e WHERE e.user.id = :userId" +
            " AND MONTH(e.expenseDate) = :month" +
             " AND YEAR(e.expenseDate) = :year")
    List<Expense> findByUserIdAndMonth(
            @Param("userId") Long userId,
            @Param("month") int month,
            @Param("year") int year
    );

    // Custom JPQL — category-wise summary
    @Query("SELECT e.category.name, SUM(e.amount) FROM Expense e " +
            "WHERE e.user.id = :userId GROUP BY e.category.name")
    List<Object[]> getCategoryWiseSummary(@Param("userId") Long userId);

    @Query("SELECT SUM(e.amount) FROM Expense e WHERE e.user.id = :userId")
    BigDecimal getTotalExpenseByUserId(@Param("userId") Long userId);


}
