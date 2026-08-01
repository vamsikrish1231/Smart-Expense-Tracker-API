package com.example.expensetracker.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.util.Map;

@Schema(description = "Response payload containing expense summary metrics and category breakdown")
public class ExpenseSummaryResponseDTO {

    @Schema(description = "Total expenditure across expenses", example = "245.75")
    private BigDecimal overallTotal;

    @Schema(description = "Total count of expenses recorded", example = "4")
    private long totalCount;

    @Schema(description = "Breakdown of total amount per category")
    private Map<String, BigDecimal> categoryTotals;

    public ExpenseSummaryResponseDTO() {
    }

    public ExpenseSummaryResponseDTO(BigDecimal overallTotal, long totalCount, Map<String, BigDecimal> categoryTotals) {
        this.overallTotal = overallTotal;
        this.totalCount = totalCount;
        this.categoryTotals = categoryTotals;
    }

    public BigDecimal getOverallTotal() {
        return overallTotal;
    }

    public void setOverallTotal(BigDecimal overallTotal) {
        this.overallTotal = overallTotal;
    }

    public long getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(long totalCount) {
        this.totalCount = totalCount;
    }

    public Map<String, BigDecimal> getCategoryTotals() {
        return categoryTotals;
    }

    public void setCategoryTotals(Map<String, BigDecimal> categoryTotals) {
        this.categoryTotals = categoryTotals;
    }
}
