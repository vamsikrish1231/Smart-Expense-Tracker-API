package com.example.expensetracker.controller;

import com.example.expensetracker.dto.ExpenseRequestDTO;
import com.example.expensetracker.repository.ExpenseRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ExpenseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ExpenseRepository repository;

    @BeforeEach
    void setUp() {
        repository.clear();
    }

    @Test
    @DisplayName("POST /api/expenses - Should create expense and return 201 Created")
    void testCreateExpenseSuccess() throws Exception {
        ExpenseRequestDTO request = new ExpenseRequestDTO("Groceries", new BigDecimal("120.50"), "Food", LocalDate.of(2026, 7, 31));

        mockMvc.perform(post("/api/expenses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", notNullValue()))
                .andExpect(jsonPath("$.title", is("Groceries")))
                .andExpect(jsonPath("$.amount", is(120.50)))
                .andExpect(jsonPath("$.category", is("Food")))
                .andExpect(jsonPath("$.date", is("2026-07-31")));
    }

    @Test
    @DisplayName("POST /api/expenses - Should return 400 Bad Request when title or amount invalid")
    void testCreateExpenseValidationFailure() throws Exception {
        ExpenseRequestDTO request = new ExpenseRequestDTO("", new BigDecimal("-10.00"), "", null);

        mockMvc.perform(post("/api/expenses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status", is(400)))
                .andExpect(jsonPath("$.details", hasSize(greaterThan(0))));
    }

    @Test
    @DisplayName("GET /api/expenses - Should list all expenses and support category query parameter")
    void testGetAllExpenses() throws Exception {
        ExpenseRequestDTO item1 = new ExpenseRequestDTO("Bus Pass", new BigDecimal("50.00"), "Transport", LocalDate.now());
        ExpenseRequestDTO item2 = new ExpenseRequestDTO("Lunch", new BigDecimal("15.00"), "Food", LocalDate.now());

        mockMvc.perform(post("/api/expenses")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(item1)));

        mockMvc.perform(post("/api/expenses")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(item2)));

        mockMvc.perform(get("/api/expenses"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));

        mockMvc.perform(get("/api/expenses").param("category", "Transport"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].category", is("Transport")));
    }

    @Test
    @DisplayName("GET /api/expenses/total - Should return total amount and category totals breakdown")
    void testGetTotalExpenses() throws Exception {
        mockMvc.perform(post("/api/expenses")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(new ExpenseRequestDTO("Item 1", new BigDecimal("100.00"), "Utilities", LocalDate.now()))));

        mockMvc.perform(post("/api/expenses")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(new ExpenseRequestDTO("Item 2", new BigDecimal("50.00"), "Utilities", LocalDate.now()))));

        mockMvc.perform(get("/api/expenses/total"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.overallTotal", is(150.00)))
                .andExpect(jsonPath("$.totalCount", is(2)))
                .andExpect(jsonPath("$.categoryTotals.Utilities", is(150.00)));
    }

    @Test
    @DisplayName("DELETE /api/expenses/{id} - Should return 204 No Content when deleted")
    void testDeleteExpenseSuccess() throws Exception {
        String responseContent = mockMvc.perform(post("/api/expenses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new ExpenseRequestDTO("Cinema", new BigDecimal("25.00"), "Entertainment", LocalDate.now()))))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        Integer id = objectMapper.readTree(responseContent).get("id").asInt();

        mockMvc.perform(delete("/api/expenses/" + id))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/expenses/" + id))
                .andExpect(status().isNotFound());
    }
}
