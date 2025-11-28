package com.bajaj.finance.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardResponse {
    private Double totalIncome;
    private Double totalExpense;
    private Double balance;
    private Double monthlyIncome;
    private Double monthlyExpense;
    private Integer totalTransactions;
    private Integer activeBudgets;
    private Integer activeGoals;
    private Map<String, Double> categoryWiseExpense;
    private Map<String, Double> monthlyTrend;
}
