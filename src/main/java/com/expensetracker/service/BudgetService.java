package com.expensetracker.service;

import com.expensetracker.model.Budget;
import com.expensetracker.model.Category;
import com.expensetracker.model.User;
import com.expensetracker.repository.BudgetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BudgetService {
    
    @Autowired
    private BudgetRepository budgetRepository;
    
    public Budget saveBudget(Budget budget) {
        return budgetRepository.save(budget);
    }
    
    public List<Budget> getAllBudgets() {
        return budgetRepository.findAll();
    }
    
    public Budget getBudgetById(Long id) {
        return budgetRepository.findById(id).orElse(null);
    }
    
    public Budget getBudgetByCategory(Category category) {
        return budgetRepository.findByCategory(category).orElse(null);
    }
    
    public void deleteBudget(Long id) {
        budgetRepository.deleteById(id);
    }
    
    public boolean budgetExistsForCategory(Category category) {
        return budgetRepository.existsByCategory(category);
    }
    
    public Budget updateBudget(Long id, Double monthlyLimit) {
        Budget budget = budgetRepository.findById(id).orElse(null);
        if (budget != null) {
            budget.setMonthlyLimit(monthlyLimit);
            return budgetRepository.save(budget);
        }
        return null;
    }
    
    // User-specific methods
    public List<Budget> getBudgetsByUser(User user) {
        return budgetRepository.findByUser(user);
    }
    
    public Budget getBudgetByCategoryAndUser(Category category, User user) {
        return budgetRepository.findByUserAndCategory(user, category).orElse(null);
    }
    
    public void deleteBudgetForUser(Long id, User user) {
        Budget budget = budgetRepository.findById(id).orElse(null);
        if (budget != null && budget.getUser().getId().equals(user.getId())) {
            budgetRepository.deleteById(id);
        }
    }
    
    public Budget updateBudgetForUser(Long id, Double monthlyLimit, User user) {
        Budget budget = budgetRepository.findById(id).orElse(null);
        if (budget != null && budget.getUser().getId().equals(user.getId())) {
            budget.setMonthlyLimit(monthlyLimit);
            return budgetRepository.save(budget);
        }
        return null;
    }
}

