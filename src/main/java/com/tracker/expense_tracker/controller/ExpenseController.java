package com.tracker.expense_tracker.controller;

import com.tracker.expense_tracker.dto.request.ExpenseRequest;
import com.tracker.expense_tracker.dto.response.ApiResponse;
import com.tracker.expense_tracker.dto.response.ExpenseResponse;
import com.tracker.expense_tracker.service.ExpenseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/expenses")
@Tag(name = "4. Expenses", description = "Expense management & analytics APIs")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    // ============ CRUD ============
    @Operation(summary = "Create new expense")
    @PostMapping
    public ResponseEntity<ApiResponse<ExpenseResponse>> createExpense(
            @RequestParam Long userId,
            @RequestParam Long categoryId,
            @Valid @RequestBody ExpenseRequest request) {

        ExpenseResponse expense = expenseService.createExpense(
                userId, categoryId, request);
        return new ResponseEntity<>(
                ApiResponse.success("Expense created successfully", expense),
                HttpStatus.CREATED);
    }
    @Operation(summary = "Get expense by ID")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ExpenseResponse>> getExpenseById(
            @PathVariable Long id) {
        ExpenseResponse expense = expenseService.getExpenseById(id);
        return ResponseEntity.ok(
                ApiResponse.success("Expense fetched", expense));
    }
    @Operation(summary = "Delete expense")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteExpense(
            @PathVariable Long id) {
        expenseService.deleteExpense(id);
        return ResponseEntity.ok(
                ApiResponse.success("Expense deleted successfully"));
    }

    // ============ FILTERING ============
    @Operation(summary = "Get all expenses for a user")
    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<List<ExpenseResponse>>> getByUser(
            @PathVariable Long userId) {
        List<ExpenseResponse> expenses = expenseService
                .getExpensesByUserId(userId);
        return ResponseEntity.ok(
                ApiResponse.success("Expenses fetched", expenses));
    }
    @Operation(summary = "Filter expenses by category")
    @GetMapping("/user/{userId}/category/{categoryId}")
    public ResponseEntity<ApiResponse<List<ExpenseResponse>>> filterByCategory(
            @PathVariable Long userId,
            @PathVariable Long categoryId) {
        List<ExpenseResponse> expenses = expenseService
                .filterByCategory(userId, categoryId);
        return ResponseEntity.ok(
                ApiResponse.success("Expenses filtered by category", expenses));
    }

    @Operation(summary = "Filter expenses by date range")
    @GetMapping("/user/{userId}/date-range")
    public ResponseEntity<ApiResponse<List<ExpenseResponse>>> filterByDate(
            @PathVariable Long userId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate endDate) {
        List<ExpenseResponse> expenses = expenseService
                .filterByDateRange(userId, startDate, endDate);
        return ResponseEntity.ok(
                ApiResponse.success("Expenses filtered by date range", expenses));
    }

    @Operation(summary = "Get monthly expenses")
    @GetMapping("/user/{userId}/monthly")
    public ResponseEntity<ApiResponse<List<ExpenseResponse>>> getMonthly(
            @PathVariable Long userId,
            @RequestParam int month,
            @RequestParam int year) {
        List<ExpenseResponse> expenses = expenseService
                .getMonthlyExpenses(userId, month, year);
        return ResponseEntity.ok(
                ApiResponse.success("Monthly expenses fetched", expenses));
    }

    // ============ ANALYTICS ============

    @Operation(summary = "Get total expense amount for user")
    @GetMapping("/user/{userId}/total")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getTotalExpense(
            @PathVariable Long userId) {
        BigDecimal total = expenseService.getTotalExpense(userId);
        Map<String, Object> data = Map.of(
                "userId", userId,
                "totalExpense", total);
        return ResponseEntity.ok(
                ApiResponse.success("Total expense fetched", data));
    }
    @Operation(summary = "Get category-wise expense summary")
    @GetMapping("/user/{userId}/summary")
    public ResponseEntity<ApiResponse<Map<String, BigDecimal>>> getCategorySummary(
            @PathVariable Long userId) {
        Map<String, BigDecimal> summary = expenseService
                .getCategoryWiseSummary(userId);
        return ResponseEntity.ok(
                ApiResponse.success("Category summary fetched", summary));
    }
}