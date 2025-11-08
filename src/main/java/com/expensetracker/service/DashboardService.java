package com.expensetracker.service;

import com.expensetracker.model.Budget;
import com.expensetracker.model.Category;
import com.expensetracker.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardService {
    
    @Autowired
    private ExpenseService expenseService;
    
    @Autowired
    private IncomeService incomeService;
    
    @Autowired
    private BudgetService budgetService;
    
    public Map<String, Object> getDashboardSummary() {
        Map<String, Object> summary = new HashMap<>();
        
        LocalDate now = LocalDate.now();
        int currentYear = now.getYear();
        int currentMonth = now.getMonthValue();
        
        // Calculate monthly totals
        Double monthlyExpenses = expenseService.calculateMonthlyTotal(currentYear, currentMonth);
        Double monthlyIncome = incomeService.calculateMonthlyIncome(currentYear, currentMonth);
        Double balance = monthlyIncome - monthlyExpenses;
        
        summary.put("monthlyExpenses", monthlyExpenses);
        summary.put("monthlyIncome", monthlyIncome);
        summary.put("balance", balance);
        summary.put("currentMonth", now.getMonth().name());
        summary.put("currentYear", currentYear);
        
        // Calculate category-wise spending and budget progress
        Map<Category, Map<String, Object>> categoryData = new HashMap<>();
        for (Category category : Category.values()) {
            Map<String, Object> data = new HashMap<>();
            Double spent = expenseService.calculateCategoryTotal(category, currentYear, currentMonth);
            Budget budget = budgetService.getBudgetByCategory(category);
            
            data.put("spent", spent);
            if (budget != null) {
                data.put("budget", budget.getMonthlyLimit());
                double percentage = (spent / budget.getMonthlyLimit()) * 100;
                data.put("percentage", Math.min(percentage, 100));
                data.put("remaining", budget.getMonthlyLimit() - spent);
            } else {
                data.put("budget", 0.0);
                data.put("percentage", 0.0);
                data.put("remaining", 0.0);
            }
            categoryData.put(category, data);
        }
        summary.put("categoryData", categoryData);
        
        return summary;
    }
    
    // User-specific dashboard
    public Map<String, Object> getDashboardSummaryForUser(User user) {
        Map<String, Object> summary = new HashMap<>();
        
        LocalDate now = LocalDate.now();
        int currentYear = now.getYear();
        int currentMonth = now.getMonthValue();
        
        // Calculate monthly totals for the user
        Double monthlyExpenses = expenseService.calculateMonthlyTotalByUser(user, currentYear, currentMonth);
        Double monthlyIncome = incomeService.calculateMonthlyIncomeByUser(user, currentYear, currentMonth);
        Double balance = monthlyIncome - monthlyExpenses;
        
        summary.put("monthlyExpenses", monthlyExpenses);
        summary.put("monthlyIncome", monthlyIncome);
        summary.put("balance", balance);
        summary.put("currentMonth", now.getMonth().name());
        summary.put("currentYear", currentYear);
        
        // Calculate category-wise spending and budget progress for the user
        Map<Category, Map<String, Object>> categoryData = new HashMap<>();
        for (Category category : Category.values()) {
            Map<String, Object> data = new HashMap<>();
            Double spent = expenseService.calculateCategoryTotalByUser(user, category, currentYear, currentMonth);
            Budget budget = budgetService.getBudgetByCategoryAndUser(category, user);
            
            data.put("spent", spent);
            if (budget != null) {
                data.put("budget", budget.getMonthlyLimit());
                double percentage = (spent / budget.getMonthlyLimit()) * 100;
                data.put("percentage", Math.min(percentage, 100));
                data.put("remaining", budget.getMonthlyLimit() - spent);
            } else {
                data.put("budget", 0.0);
                data.put("percentage", 0.0);
                data.put("remaining", 0.0);
            }
            categoryData.put(category, data);
        }
        summary.put("categoryData", categoryData);
        
        return summary;
    }
}

