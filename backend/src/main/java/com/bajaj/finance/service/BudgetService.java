package com.bajaj.finance.service;

import com.bajaj.finance.model.Budget;
import com.bajaj.finance.model.Category;
import com.bajaj.finance.model.Transaction;
import com.bajaj.finance.model.User;
import com.bajaj.finance.repository.BudgetRepository;
import com.bajaj.finance.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class BudgetService {

    @Autowired
    private BudgetRepository budgetRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    public List<Budget> getAllBudgets(User user) {
        return budgetRepository.findByUser(user);
    }

    public List<Budget> getActiveBudgets(User user) {
        return budgetRepository.findByUserAndIsActiveTrue(user);
    }

    public Budget getBudgetById(Long id, User user) {
        Budget budget = budgetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Budget not found"));
        
        if (!budget.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized access to budget");
        }
        
        return budget;
    }

    @Transactional
    public Budget createBudget(Budget budget, User user) {
        budget.setUser(user);
        budget.setSpentAmount(0.0);
        Budget savedBudget = budgetRepository.save(budget);
        
        // Calculate initial spent amount
        updateBudgetSpending(user, budget.getCategory(), LocalDate.now());
        
        return budgetRepository.findById(savedBudget.getId()).get();
    }

    @Transactional
    public Budget updateBudget(Long id, Budget budgetDetails, User user) {
        Budget budget = getBudgetById(id, user);
        
        budget.setName(budgetDetails.getName());
        budget.setAmount(budgetDetails.getAmount());
        budget.setCategory(budgetDetails.getCategory());
        budget.setPeriod(budgetDetails.getPeriod());
        budget.setStartDate(budgetDetails.getStartDate());
        budget.setEndDate(budgetDetails.getEndDate());
        budget.setAlertThreshold(budgetDetails.getAlertThreshold());
        budget.setIsActive(budgetDetails.getIsActive());
        
        Budget updatedBudget = budgetRepository.save(budget);
        
        // Recalculate spent amount
        updateBudgetSpending(user, budget.getCategory(), LocalDate.now());
        
        return budgetRepository.findById(updatedBudget.getId()).get();
    }

    @Transactional
    public void deleteBudget(Long id, User user) {
        Budget budget = getBudgetById(id, user);
        budgetRepository.delete(budget);
    }

    @Transactional
    public void updateBudgetSpending(User user, Category category, LocalDate transactionDate) {
        List<Budget> budgets = budgetRepository.findByUserAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                user, transactionDate, transactionDate);
        
        for (Budget budget : budgets) {
            if (budget.getCategory() == null || budget.getCategory().getId().equals(category.getId())) {
                Double spentAmount = transactionRepository.sumAmountByUserAndTypeAndDateRange(
                        user, Transaction.TransactionType.EXPENSE, budget.getStartDate(), budget.getEndDate());
                
                if (budget.getCategory() != null) {
                    // Category-specific budget
                    List<Transaction> categoryTransactions = transactionRepository.findByUserAndDateRangeAndType(
                            user, budget.getStartDate(), budget.getEndDate(), Transaction.TransactionType.EXPENSE);
                    spentAmount = categoryTransactions.stream()
                            .filter(t -> t.getCategory().getId().equals(category.getId()))
                            .mapToDouble(Transaction::getAmount)
                            .sum();
                }
                
                budget.setSpentAmount(spentAmount != null ? spentAmount : 0.0);
                budgetRepository.save(budget);
            }
        }
    }
}
