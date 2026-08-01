package com.example.expensetracker.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDate;

@Schema(description = "Response payload representing an expense")
public class ExpenseResponseDTO {

    @Schema(description = "Unique ID of the expense", example = "1")
    private Long id;

    @Schema(description = "Title or description of the expense", example = "Grocery Shopping")
    private String title;

    @Schema(description = "Amount spent", example = "85.50")
    private BigDecimal amount;

    @Schema(description = "Category of expense", example = "Food")
    private String category;

    @Schema(description = "Date of expense", example = "2026-07-31")
    private LocalDate date;

    public ExpenseResponseDTO() {
    }

    public ExpenseResponseDTO(Long id, String title, BigDecimal amount, String category, LocalDate date) {
        this.id = id;
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
