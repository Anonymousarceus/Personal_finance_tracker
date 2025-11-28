package com.bajaj.finance.repository;

import com.bajaj.finance.model.Goal;
import com.bajaj.finance.model.Goal.GoalStatus;
import com.bajaj.finance.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GoalRepository extends JpaRepository<Goal, Long> {
    List<Goal> findByUser(User user);
    List<Goal> findByUserAndStatus(User user, GoalStatus status);
}
