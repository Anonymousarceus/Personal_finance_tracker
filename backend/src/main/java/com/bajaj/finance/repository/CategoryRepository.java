package com.bajaj.finance.repository;

import com.bajaj.finance.model.Category;
import com.bajaj.finance.model.Category.TransactionType;
import com.bajaj.finance.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findByUser(User user);
    List<Category> findByUserAndType(User user, TransactionType type);
    List<Category> findByIsDefaultTrue();
}
