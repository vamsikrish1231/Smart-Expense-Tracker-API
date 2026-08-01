package com.example.expensetracker.repository;

import com.example.expensetracker.model.Expense;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class InMemoryExpenseRepository implements ExpenseRepository {

    private final Map<Long, Expense> expenses = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    @Override
    public Expense save(Expense expense) {
        if (expense.getId() == null) {
            expense.setId(idGenerator.incrementAndGet());
        }
        expenses.put(expense.getId(), expense);
        return expense;
    }

    @Override
    public Optional<Expense> findById(Long id) {
        return Optional.ofNullable(expenses.get(id));
    }

    @Override
    public List<Expense> findAll() {
        return new ArrayList<>(expenses.values());
    }

    @Override
    public List<Expense> findByCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            return findAll();
        }
        return expenses.values().stream()
                .filter(e -> e.getCategory() != null && e.getCategory().equalsIgnoreCase(category.trim()))
                .collect(Collectors.toList());
    }

    @Override
    public boolean deleteById(Long id) {
        return expenses.remove(id) != null;
    }

    @Override
    public void clear() {
        expenses.clear();
        idGenerator.set(0);
    }
}
