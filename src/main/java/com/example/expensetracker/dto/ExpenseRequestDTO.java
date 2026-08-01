package com.example.expensetracker.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDate;

@Schema(description = "Request payload for creating or updating an expense")
public class ExpenseRequestDTO {

    @NotBlank(message = "Title is required and must not be blank")
    @Schema(description = "Title or description of the expense", example = "Grocery Shopping")
    private String title;

    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be greater than zero")
    @Schema(description = "Amount spent", example = "85.50")
    private BigDecimal amount;

    @NotBlank(message = "Category is required and must not be blank")
    @Schema(description = "Category of expense", example = "Food")
    private String category;

    @NotNull(message = "Date is required")
    @Schema(description = "Date of expense in YYYY-MM-DD format", example = "2026-07-31")
    private LocalDate date;

    public ExpenseRequestDTO() {
    }

    public ExpenseRequestDTO(String title, BigDecimal amount, String category, LocalDate date) {
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
