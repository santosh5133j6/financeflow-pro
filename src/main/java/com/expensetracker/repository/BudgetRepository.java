package com.expensetracker.repository;

import com.expensetracker.model.Budget;
import com.expensetracker.model.Category;
import com.expensetracker.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BudgetRepository extends JpaRepository<Budget, Long> {
    
    Optional<Budget> findByCategory(Category category);
    
    boolean existsByCategory(Category category);
    
    // User-specific queries
    List<Budget> findByUser(User user);
    
    Optional<Budget> findByUserAndCategory(User user, Category category);
    
    boolean existsByUserAndCategory(User user, Category category);
}

