package com.bajaj.finance.service;

import com.bajaj.finance.model.Transaction;
import com.bajaj.finance.model.Transaction.TransactionType;
import com.bajaj.finance.model.User;
import com.bajaj.finance.model.Category;
import com.bajaj.finance.repository.TransactionRepository;
import com.bajaj.finance.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private BudgetService budgetService;

    public List<Transaction> getAllTransactions(User user) {
        return transactionRepository.findByUser(user);
    }

    public List<Transaction> getTransactionsByType(User user, TransactionType type) {
        return transactionRepository.findByUserAndType(user, type);
    }

    public List<Transaction> getTransactionsByDateRange(User user, LocalDate startDate, LocalDate endDate) {
        return transactionRepository.findByUserAndTransactionDateBetween(user, startDate, endDate);
    }

    public Transaction getTransactionById(Long id, User user) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
        
        if (!transaction.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized access to transaction");
        }
        
        return transaction;
    }

    @Transactional
    public Transaction createTransaction(Transaction transaction, User user) {
        Category category = categoryRepository.findById(transaction.getCategory().getId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        
        transaction.setUser(user);
        transaction.setCategory(category);
        Transaction savedTransaction = transactionRepository.save(transaction);
        
        // Update budget spent amount if applicable
        if (transaction.getType() == TransactionType.EXPENSE) {
            budgetService.updateBudgetSpending(user, category, transaction.getTransactionDate());
        }
        
        return savedTransaction;
    }

    @Transactional
    public Transaction updateTransaction(Long id, Transaction transactionDetails, User user) {
        Transaction transaction = getTransactionById(id, user);
        
        transaction.setAmount(transactionDetails.getAmount());
        transaction.setType(transactionDetails.getType());
        transaction.setDescription(transactionDetails.getDescription());
        transaction.setTransactionDate(transactionDetails.getTransactionDate());
        transaction.setPaymentMethod(transactionDetails.getPaymentMethod());
        transaction.setNotes(transactionDetails.getNotes());
        
        if (transactionDetails.getCategory() != null) {
            Category category = categoryRepository.findById(transactionDetails.getCategory().getId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            transaction.setCategory(category);
        }
        
        Transaction updatedTransaction = transactionRepository.save(transaction);
        
        // Update budget spending
        if (transaction.getType() == TransactionType.EXPENSE) {
            budgetService.updateBudgetSpending(user, transaction.getCategory(), transaction.getTransactionDate());
        }
        
        return updatedTransaction;
    }

    @Transactional
    public void deleteTransaction(Long id, User user) {
        Transaction transaction = getTransactionById(id, user);
        transactionRepository.delete(transaction);
        
        // Update budget spending after deletion
        if (transaction.getType() == TransactionType.EXPENSE) {
            budgetService.updateBudgetSpending(user, transaction.getCategory(), transaction.getTransactionDate());
        }
    }

    public Double getTotalIncome(User user, LocalDate startDate, LocalDate endDate) {
        Double total = transactionRepository.sumAmountByUserAndTypeAndDateRange(user, TransactionType.INCOME, startDate, endDate);
        return total != null ? total : 0.0;
    }

    public Double getTotalExpense(User user, LocalDate startDate, LocalDate endDate) {
        Double total = transactionRepository.sumAmountByUserAndTypeAndDateRange(user, TransactionType.EXPENSE, startDate, endDate);
        return total != null ? total : 0.0;
    }

    public List<Object[]> getCategoryWiseExpense(User user, LocalDate startDate, LocalDate endDate) {
        return transactionRepository.getCategoryWiseExpense(user, TransactionType.EXPENSE, startDate, endDate);
    }
}
