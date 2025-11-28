package com.bajaj.finance.controller;

import com.bajaj.finance.model.Budget;
import com.bajaj.finance.model.User;
import com.bajaj.finance.service.BudgetService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/budgets")
@CrossOrigin(origins = "*", maxAge = 3600)
@SecurityRequirement(name = "Bearer Authentication")
@Tag(name = "Budgets", description = "Budget Management APIs")
public class BudgetController {

    @Autowired
    private BudgetService budgetService;
    
    @Autowired
    private com.bajaj.finance.repository.UserRepository userRepository;

    private User getCurrentUser(UserDetails userDetails) {
        return userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @GetMapping
    @Operation(summary = "Get all budgets", description = "Get all budgets for the current user")
    public ResponseEntity<List<Budget>> getAllBudgets(@AuthenticationPrincipal UserDetails userDetails) {
        User user = getCurrentUser(userDetails);
        List<Budget> budgets = budgetService.getAllBudgets(user);
        return ResponseEntity.ok(budgets);
    }

    @GetMapping("/active")
    @Operation(summary = "Get active budgets", description = "Get all active budgets")
    public ResponseEntity<List<Budget>> getActiveBudgets(@AuthenticationPrincipal UserDetails userDetails) {
        User user = getCurrentUser(userDetails);
        List<Budget> budgets = budgetService.getActiveBudgets(user);
        return ResponseEntity.ok(budgets);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get budget by ID", description = "Get a specific budget by ID")
    public ResponseEntity<Budget> getBudgetById(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        User user = getCurrentUser(userDetails);
        Budget budget = budgetService.getBudgetById(id, user);
        return ResponseEntity.ok(budget);
    }

    @PostMapping
    @Operation(summary = "Create budget", description = "Create a new budget")
    public ResponseEntity<Budget> createBudget(
            @Valid @RequestBody Budget budget,
            @AuthenticationPrincipal UserDetails userDetails) {
        User user = getCurrentUser(userDetails);
        Budget createdBudget = budgetService.createBudget(budget, user);
        return ResponseEntity.ok(createdBudget);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update budget", description = "Update an existing budget")
    public ResponseEntity<Budget> updateBudget(
            @PathVariable Long id,
            @Valid @RequestBody Budget budget,
            @AuthenticationPrincipal UserDetails userDetails) {
        User user = getCurrentUser(userDetails);
        Budget updatedBudget = budgetService.updateBudget(id, budget, user);
        return ResponseEntity.ok(updatedBudget);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete budget", description = "Delete a budget")
    public ResponseEntity<?> deleteBudget(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        User user = getCurrentUser(userDetails);
        budgetService.deleteBudget(id, user);
        return ResponseEntity.ok().build();
    }
}
