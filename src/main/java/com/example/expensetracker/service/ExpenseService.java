package com.example.expensetracker.service;

import com.example.expensetracker.dto.ExpenseRequestDTO;
import com.example.expensetracker.dto.ExpenseResponseDTO;
import com.example.expensetracker.dto.ExpenseSummaryResponseDTO;
import com.example.expensetracker.exception.ExpenseNotFoundException;
import com.example.expensetracker.model.Expense;
import com.example.expensetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ExpenseService {

    private final ExpenseRepository repository;

    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

    public ExpenseResponseDTO createExpense(ExpenseRequestDTO dto) {
        Expense expense = new Expense();
        expense.setTitle(dto.getTitle().trim());
        expense.setAmount(dto.getAmount());
        expense.setCategory(dto.getCategory().trim());
        expense.setDate(dto.getDate());

        Expense saved = repository.save(expense);
        return mapToDTO(saved);
    }

    public List<ExpenseResponseDTO> getAllExpenses(Optional<String> category) {
        List<Expense> list = category.isPresent() && !category.get().trim().isEmpty()
                ? repository.findByCategory(category.get().trim())
                : repository.findAll();

        return list.stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public ExpenseResponseDTO getExpenseById(Long id) {
        Expense expense = repository.findById(id)
                .orElseThrow(() -> new ExpenseNotFoundException(id));
        return mapToDTO(expense);
    }

    public List<ExpenseResponseDTO> filterByCategory(String category) {
        return repository.findByCategory(category).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public ExpenseSummaryResponseDTO calculateSummary(Optional<String> category) {
        List<Expense> list = category.isPresent() && !category.get().trim().isEmpty()
                ? repository.findByCategory(category.get().trim())
                : repository.findAll();

        BigDecimal total = list.stream()
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, BigDecimal> categoryTotals = list.stream()
                .collect(Collectors.groupingBy(
                        Expense::getCategory,
                        Collectors.reducing(BigDecimal.ZERO, Expense::getAmount, BigDecimal::add)
                ));

        return new ExpenseSummaryResponseDTO(total, list.size(), categoryTotals);
    }

    public void deleteExpense(Long id) {
        if (!repository.findById(id).isPresent()) {
            throw new ExpenseNotFoundException(id);
        }
        repository.deleteById(id);
    }

    private ExpenseResponseDTO mapToDTO(Expense expense) {
        return new ExpenseResponseDTO(
                expense.getId(),
                expense.getTitle(),
                expense.getAmount(),
                expense.getCategory(),
                expense.getDate()
        );
    }
}
