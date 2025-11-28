package com.bajaj.finance.service;

import com.bajaj.finance.model.Goal;
import com.bajaj.finance.model.User;
import com.bajaj.finance.repository.GoalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GoalService {

    @Autowired
    private GoalRepository goalRepository;

    public List<Goal> getAllGoals(User user) {
        return goalRepository.findByUser(user);
    }

    public List<Goal> getGoalsByStatus(User user, Goal.GoalStatus status) {
        return goalRepository.findByUserAndStatus(user, status);
    }

    public Goal getGoalById(Long id, User user) {
        Goal goal = goalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Goal not found"));
        
        if (!goal.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized access to goal");
        }
        
        return goal;
    }

    @Transactional
    public Goal createGoal(Goal goal, User user) {
        goal.setUser(user);
        goal.setCurrentAmount(goal.getCurrentAmount() != null ? goal.getCurrentAmount() : 0.0);
        goal.setStatus(Goal.GoalStatus.IN_PROGRESS);
        return goalRepository.save(goal);
    }

    @Transactional
    public Goal updateGoal(Long id, Goal goalDetails, User user) {
        Goal goal = getGoalById(id, user);
        
        goal.setName(goalDetails.getName());
        goal.setDescription(goalDetails.getDescription());
        goal.setTargetAmount(goalDetails.getTargetAmount());
        goal.setCurrentAmount(goalDetails.getCurrentAmount());
        goal.setTargetDate(goalDetails.getTargetDate());
        goal.setStatus(goalDetails.getStatus());
        goal.setIcon(goalDetails.getIcon());
        goal.setColor(goalDetails.getColor());
        
        // Auto-complete if target reached
        if (goal.getCurrentAmount() >= goal.getTargetAmount() && goal.getStatus() == Goal.GoalStatus.IN_PROGRESS) {
            goal.setStatus(Goal.GoalStatus.COMPLETED);
        }
        
        return goalRepository.save(goal);
    }

    @Transactional
    public Goal contributeToGoal(Long id, Double amount, User user) {
        Goal goal = getGoalById(id, user);
        
        goal.setCurrentAmount(goal.getCurrentAmount() + amount);
        
        // Auto-complete if target reached
        if (goal.getCurrentAmount() >= goal.getTargetAmount() && goal.getStatus() == Goal.GoalStatus.IN_PROGRESS) {
            goal.setStatus(Goal.GoalStatus.COMPLETED);
        }
        
        return goalRepository.save(goal);
    }

    @Transactional
    public void deleteGoal(Long id, User user) {
        Goal goal = getGoalById(id, user);
        goalRepository.delete(goal);
    }
}
