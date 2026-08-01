package com.example.expensetracker.service;

import com.example.expensetracker.dto.ExpenseRequestDTO;
import com.example.expensetracker.dto.ExpenseResponseDTO;
import com.example.expensetracker.dto.ExpenseSummaryResponseDTO;
import com.example.expensetracker.exception.ExpenseNotFoundException;
import com.example.expensetracker.repository.InMemoryExpenseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ExpenseServiceTest {

    private InMemoryExpenseRepository repository;
    private ExpenseService service;

    @BeforeEach
    void setUp() {
        repository = new InMemoryExpenseRepository();
        repository.clear();
        service = new ExpenseService(repository);
    }

    @Test
    @DisplayName("Should create an expense successfully")
    void testCreateExpense() {
        ExpenseRequestDTO request = new ExpenseRequestDTO("Lunch", new BigDecimal("25.50"), "Food", LocalDate.now());
        ExpenseResponseDTO response = service.createExpense(request);

        assertNotNull(response.getId());
        assertEquals("Lunch", response.getTitle());
        assertEquals(new BigDecimal("25.50"), response.getAmount());
        assertEquals("Food", response.getCategory());
    }

    @Test
    @DisplayName("Should get all expenses and filter by category")
    void testGetAllExpensesAndFilter() {
        service.createExpense(new ExpenseRequestDTO("Burger", new BigDecimal("15.00"), "Food", LocalDate.now()));
        service.createExpense(new ExpenseRequestDTO("Taxi", new BigDecimal("30.00"), "Transport", LocalDate.now()));
        service.createExpense(new ExpenseRequestDTO("Pizza", new BigDecimal("20.00"), "Food", LocalDate.now()));

        List<ExpenseResponseDTO> all = service.getAllExpenses(Optional.empty());
        assertEquals(3, all.size());

        List<ExpenseResponseDTO> foodOnly = service.getAllExpenses(Optional.of("Food"));
        assertEquals(2, foodOnly.size());
        assertTrue(foodOnly.stream().allMatch(e -> e.getCategory().equalsIgnoreCase("Food")));
    }

    @Test
    @DisplayName("Should calculate overall total and category breakdown")
    void testCalculateSummary() {
        service.createExpense(new ExpenseRequestDTO("Dinner", new BigDecimal("50.00"), "Food", LocalDate.now()));
        service.createExpense(new ExpenseRequestDTO("Bus", new BigDecimal("10.00"), "Transport", LocalDate.now()));
        service.createExpense(new ExpenseRequestDTO("Coffee", new BigDecimal("5.00"), "Food", LocalDate.now()));

        ExpenseSummaryResponseDTO summary = service.calculateSummary(Optional.empty());
        assertEquals(new BigDecimal("65.00"), summary.getOverallTotal());
        assertEquals(3, summary.getTotalCount());
        assertEquals(new BigDecimal("55.00"), summary.getCategoryTotals().get("Food"));
        assertEquals(new BigDecimal("10.00"), summary.getCategoryTotals().get("Transport"));
    }

    @Test
    @DisplayName("Should delete an expense and throw when getting non-existent expense")
    void testDeleteExpense() {
        ExpenseResponseDTO created = service.createExpense(new ExpenseRequestDTO("Movie", new BigDecimal("18.00"), "Entertainment", LocalDate.now()));
        Long id = created.getId();

        service.deleteExpense(id);

        assertThrows(ExpenseNotFoundException.class, () -> service.getExpenseById(id));
    }
}
