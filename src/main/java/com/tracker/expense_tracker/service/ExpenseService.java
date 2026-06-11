package com.tracker.expense_tracker.service;


import com.tracker.expense_tracker.dto.request.ExpenseRequest;
import com.tracker.expense_tracker.dto.response.ExpenseResponse;
import com.tracker.expense_tracker.entity.Category;
import com.tracker.expense_tracker.entity.Expense;
import com.tracker.expense_tracker.entity.User;
import com.tracker.expense_tracker.exception.ResourceNotFoundException;
import com.tracker.expense_tracker.repository.CategoryRepository;
import com.tracker.expense_tracker.repository.ExpenseRepository;
import com.tracker.expense_tracker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public ExpenseService(ExpenseRepository expenseRepository,
                          UserRepository userRepository,
                          CategoryRepository categoryRepository) {
        this.expenseRepository = expenseRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }

    // CREATE expense with relationships
    public ExpenseResponse createExpense(Long userId, Long categoryId,
                                 ExpenseRequest request) {
        // Find user
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + userId));

        // Find category
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Category not found with id: " + categoryId));

        Expense expense = Expense.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .amount(request.getAmount())
                .expenseDate(request.getExpenseDate())
                .user(user)
                .category(category)
                .build();

        Expense saved = expenseRepository.save(expense);
        return toResponse(saved);
    }


    // GET expenses by user
    public List<ExpenseResponse> getExpensesByUserId(Long userId) {
         userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + userId));
         return expenseRepository.findByUserId(userId).stream()
                 .map(this::toResponse)
                 .toList();
    }

    // GET all expenses
    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    // GET expense by id
    public ExpenseResponse getExpenseById(Long id) {
       Expense expense = expenseRepository.findById(id)
               .orElseThrow(() -> new ResourceNotFoundException(
                       "Expense not found with id " + id));
       return toResponse(expense);
    }

    // DELETE expense
    public void deleteExpense(Long id) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Expense not found with id " + id));
        expenseRepository.delete(expense);

    }

    // ============ FILTERING ============

    public List<ExpenseResponse> getExpenseByUserId(Long userId){
        return expenseRepository.findByUserId(userId).stream()
                .map(this::toResponse)
                .toList();
    }

    public List<ExpenseResponse> filterByCategory (Long userId, Long categoryId){
        return expenseRepository.findByUserIdAndCategoryId(userId,categoryId).stream()
                .map(this::toResponse)
                .toList();
    }

    public List<ExpenseResponse> getMonthlyExpenses(Long userId, int month,int year) {
        return expenseRepository.findByUserIdAndMonth(userId,month,year).stream()
                .map(this::toResponse)
                .toList();
    }

    public BigDecimal getTotalExpense(Long userId) {
        BigDecimal total = expenseRepository.getTotalExpenseByUserId(userId);
        return total != null ? total : BigDecimal.ZERO;
    }

    public Map<String,BigDecimal> getCategoryWiseSummary(Long userId) {
        List<Object[]> results = expenseRepository.getCategoryWiseSummary(userId);

        Map<String,BigDecimal> summary = new LinkedHashMap<>();
        for(Object[] row : results) {
            String categoryName = (String) row[0];
            BigDecimal amount = (BigDecimal) row[1];
            summary.put(categoryName,amount);
        }
        return summary;
    }

    public List<ExpenseResponse> filterByDateRange(Long userId, LocalDate startDate, LocalDate endDate) {
        return expenseRepository.findByUserIdAndExpenseDateBetween(
                userId, startDate, endDate).stream()
                .map(this::toResponse)
                .toList();
    }

    private ExpenseResponse toResponse(Expense expense) {
        return ExpenseResponse.builder()
                .id(expense.getId())
                .title(expense.getTitle())
                .description(expense.getDescription())
                .amount(expense.getAmount())
                .expenseDate(expense.getExpenseDate())
                .userName(expense.getUser().getName())
                .categoryName(expense.getCategory().getName())
                .build();
    }
}