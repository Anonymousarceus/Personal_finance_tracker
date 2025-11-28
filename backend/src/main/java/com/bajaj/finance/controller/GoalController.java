package com.bajaj.finance.controller;

import com.bajaj.finance.model.Goal;
import com.bajaj.finance.model.User;
import com.bajaj.finance.service.GoalService;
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
import java.util.Map;

@RestController
@RequestMapping("/api/goals")
@CrossOrigin(origins = "*", maxAge = 3600)
@SecurityRequirement(name = "Bearer Authentication")
@Tag(name = "Goals", description = "Goal Management APIs")
public class GoalController {

    @Autowired
    private GoalService goalService;
    
    @Autowired
    private com.bajaj.finance.repository.UserRepository userRepository;

    private User getCurrentUser(UserDetails userDetails) {
        return userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @GetMapping
    @Operation(summary = "Get all goals", description = "Get all goals for the current user")
    public ResponseEntity<List<Goal>> getAllGoals(@AuthenticationPrincipal UserDetails userDetails) {
        User user = getCurrentUser(userDetails);
        List<Goal> goals = goalService.getAllGoals(user);
        return ResponseEntity.ok(goals);
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get goals by status", description = "Get goals filtered by status")
    public ResponseEntity<List<Goal>> getGoalsByStatus(
            @PathVariable Goal.GoalStatus status,
            @AuthenticationPrincipal UserDetails userDetails) {
        User user = getCurrentUser(userDetails);
        List<Goal> goals = goalService.getGoalsByStatus(user, status);
        return ResponseEntity.ok(goals);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get goal by ID", description = "Get a specific goal by ID")
    public ResponseEntity<Goal> getGoalById(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        User user = getCurrentUser(userDetails);
        Goal goal = goalService.getGoalById(id, user);
        return ResponseEntity.ok(goal);
    }

    @PostMapping
    @Operation(summary = "Create goal", description = "Create a new goal")
    public ResponseEntity<Goal> createGoal(
            @Valid @RequestBody Goal goal,
            @AuthenticationPrincipal UserDetails userDetails) {
        User user = getCurrentUser(userDetails);
        Goal createdGoal = goalService.createGoal(goal, user);
        return ResponseEntity.ok(createdGoal);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update goal", description = "Update an existing goal")
    public ResponseEntity<Goal> updateGoal(
            @PathVariable Long id,
            @Valid @RequestBody Goal goal,
            @AuthenticationPrincipal UserDetails userDetails) {
        User user = getCurrentUser(userDetails);
        Goal updatedGoal = goalService.updateGoal(id, goal, user);
        return ResponseEntity.ok(updatedGoal);
    }

    @PostMapping("/{id}/contribute")
    @Operation(summary = "Contribute to goal", description = "Add contribution to a goal")
    public ResponseEntity<Goal> contributeToGoal(
            @PathVariable Long id,
            @RequestBody Map<String, Double> contribution,
            @AuthenticationPrincipal UserDetails userDetails) {
        User user = getCurrentUser(userDetails);
        Double amount = contribution.get("amount");
        Goal updatedGoal = goalService.contributeToGoal(id, amount, user);
        return ResponseEntity.ok(updatedGoal);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete goal", description = "Delete a goal")
    public ResponseEntity<?> deleteGoal(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        User user = getCurrentUser(userDetails);
        goalService.deleteGoal(id, user);
        return ResponseEntity.ok().build();
    }
}
