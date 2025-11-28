package com.bajaj.finance.service;

import com.bajaj.finance.dto.DashboardResponse;
import com.bajaj.finance.model.Transaction;
import com.bajaj.finance.model.User;
import com.bajaj.finance.repository.BudgetRepository;
import com.bajaj.finance.repository.GoalRepository;
import com.bajaj.finance.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DashboardService {

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private BudgetRepository budgetRepository;

    @Autowired
    private GoalRepository goalRepository;

    public DashboardResponse getDashboardData(User user) {
        LocalDate today = LocalDate.now();
        LocalDate startOfMonth = today.withDayOfMonth(1);
        LocalDate endOfMonth = today.withDayOfMonth(today.lengthOfMonth());
        
        // Overall totals
        Double totalIncome = transactionService.getTotalIncome(user, LocalDate.of(2000, 1, 1), today);
        Double totalExpense = transactionService.getTotalExpense(user, LocalDate.of(2000, 1, 1), today);
        Double balance = totalIncome - totalExpense;
        
        // Monthly totals
        Double monthlyIncome = transactionService.getTotalIncome(user, startOfMonth, endOfMonth);
        Double monthlyExpense = transactionService.getTotalExpense(user, startOfMonth, endOfMonth);
        
        // Transaction count
        Integer totalTransactions = transactionRepository.findByUser(user).size();
        
        // Active budgets and goals
        Integer activeBudgets = budgetRepository.findByUserAndIsActiveTrue(user).size();
        Integer activeGoals = goalRepository.findByUserAndStatus(user, com.bajaj.finance.model.Goal.GoalStatus.IN_PROGRESS).size();
        
        // Category-wise expense for current month
        Map<String, Double> categoryWiseExpense = new HashMap<>();
        List<Object[]> categoryData = transactionService.getCategoryWiseExpense(user, startOfMonth, endOfMonth);
        for (Object[] data : categoryData) {
            categoryWiseExpense.put((String) data[0], (Double) data[1]);
        }
        
        // Monthly trend (last 6 months)
        Map<String, Double> monthlyTrend = new HashMap<>();
        for (int i = 5; i >= 0; i--) {
            YearMonth month = YearMonth.now().minusMonths(i);
            LocalDate start = month.atDay(1);
            LocalDate end = month.atEndOfMonth();
            Double expense = transactionService.getTotalExpense(user, start, end);
            monthlyTrend.put(month.toString(), expense);
        }
        
        return new DashboardResponse(
                totalIncome, totalExpense, balance,
                monthlyIncome, monthlyExpense,
                totalTransactions, activeBudgets, activeGoals,
                categoryWiseExpense, monthlyTrend
        );
    }
}
