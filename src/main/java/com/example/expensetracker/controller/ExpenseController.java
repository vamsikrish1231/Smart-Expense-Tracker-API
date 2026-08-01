package com.example.expensetracker.controller;

import com.example.expensetracker.dto.ExpenseRequestDTO;
import com.example.expensetracker.dto.ExpenseResponseDTO;
import com.example.expensetracker.dto.ExpenseSummaryResponseDTO;
import com.example.expensetracker.service.ExpenseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/expenses")
@Tag(name = "Expenses", description = "Endpoints for managing personal expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping
    @Operation(summary = "Add a new expense", description = "Creates a new expense record with title, amount, category, and date.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Expense created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request payload or validation failure")
    })
    public ResponseEntity<ExpenseResponseDTO> createExpense(@Valid @RequestBody ExpenseRequestDTO requestDTO) {
        ExpenseResponseDTO created = expenseService.createExpense(requestDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "View all expenses", description = "Retrieves all expenses. Can be filtered using optional 'category' query parameter.")
    @ApiResponse(responseCode = "200", description = "List of expenses retrieved successfully")
    public ResponseEntity<List<ExpenseResponseDTO>> getAllExpenses(
            @Parameter(description = "Optional category to filter by", example = "Food")
            @RequestParam(required = false) String category) {
        List<ExpenseResponseDTO> expenses = expenseService.getAllExpenses(Optional.ofNullable(category));
        return ResponseEntity.ok(expenses);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get expense by ID", description = "Retrieves a single expense record by its unique ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Expense retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Expense not found")
    })
    public ResponseEntity<ExpenseResponseDTO> getExpenseById(@PathVariable Long id) {
        ExpenseResponseDTO expense = expenseService.getExpenseById(id);
        return ResponseEntity.ok(expense);
    }

    @GetMapping("/category/{category}")
    @Operation(summary = "Filter expenses by category path variable", description = "Retrieves expenses filtered by category.")
    @ApiResponse(responseCode = "200", description = "Expenses retrieved successfully")
    public ResponseEntity<List<ExpenseResponseDTO>> filterByCategory(@PathVariable String category) {
        List<ExpenseResponseDTO> expenses = expenseService.filterByCategory(category);
        return ResponseEntity.ok(expenses);
    }

    @GetMapping("/total")
    @Operation(summary = "Calculate total expenses", description = "Calculates total expenditure overall or by specific category, with category-wise totals breakdown.")
    @ApiResponse(responseCode = "200", description = "Expense totals calculated successfully")
    public ResponseEntity<ExpenseSummaryResponseDTO> getTotalExpenses(
            @Parameter(description = "Optional category filter for total calculation", example = "Transport")
            @RequestParam(required = false) String category) {
        ExpenseSummaryResponseDTO summary = expenseService.calculateSummary(Optional.ofNullable(category));
        return ResponseEntity.ok(summary);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an expense", description = "Deletes an existing expense record by ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Expense deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Expense not found")
    })
    public ResponseEntity<Void> deleteExpense(@PathVariable Long id) {
        expenseService.deleteExpense(id);
        return ResponseEntity.noContent().build();
    }
}
