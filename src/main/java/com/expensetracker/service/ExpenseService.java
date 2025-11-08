package com.expensetracker.service;

import com.expensetracker.model.Category;
import com.expensetracker.model.Expense;
import com.expensetracker.model.User;
import com.expensetracker.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@Service
public class ExpenseService {
    
    @Autowired
    private ExpenseRepository expenseRepository;
    
    public Expense addExpense(Expense expense) {
        return expenseRepository.save(expense);
    }
    
    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }
    
    public Expense getExpenseById(Long id) {
        return expenseRepository.findById(id).orElse(null);
    }
    
    public void deleteExpense(Long id) {
        expenseRepository.deleteById(id);
    }
    
    public List<Expense> getMonthlyExpenses(int year, int month) {
        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDate startDate = yearMonth.atDay(1);
        LocalDate endDate = yearMonth.atEndOfMonth();
        return expenseRepository.findByDateBetween(startDate, endDate);
    }
    
    public Double calculateMonthlyTotal(int year, int month) {
        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDate startDate = yearMonth.atDay(1);
        LocalDate endDate = yearMonth.atEndOfMonth();
        Double total = expenseRepository.calculateTotalByDateRange(startDate, endDate);
        return total != null ? total : 0.0;
    }
    
    public Double calculateCategoryTotal(Category category, int year, int month) {
        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDate startDate = yearMonth.atDay(1);
        LocalDate endDate = yearMonth.atEndOfMonth();
        Double total = expenseRepository.calculateTotalByCategoryAndDateRange(category, startDate, endDate);
        return total != null ? total : 0.0;
    }
    
    public List<Expense> getRecentExpenses() {
        return expenseRepository.findTop10ByOrderByDateDesc();
    }
    
    public List<Expense> getExpensesByCategory(Category category) {
        return expenseRepository.findByCategory(category);
    }
    
    public List<Expense> getExpensesByDateRange(LocalDate startDate, LocalDate endDate) {
        return expenseRepository.findByDateBetween(startDate, endDate);
    }
    
    // User-specific methods
    public List<Expense> getExpensesByUser(User user) {
        return expenseRepository.findByUser(user);
    }
    
    public List<Expense> getMonthlyExpensesByUser(User user, int year, int month) {
        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDate startDate = yearMonth.atDay(1);
        LocalDate endDate = yearMonth.atEndOfMonth();
        return expenseRepository.findByUserAndDateBetween(user, startDate, endDate);
    }
    
    public Double calculateMonthlyTotalByUser(User user, int year, int month) {
        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDate startDate = yearMonth.atDay(1);
        LocalDate endDate = yearMonth.atEndOfMonth();
        Double total = expenseRepository.calculateTotalByUserAndDateRange(user, startDate, endDate);
        return total != null ? total : 0.0;
    }
    
    public Double calculateCategoryTotalByUser(User user, Category category, int year, int month) {
        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDate startDate = yearMonth.atDay(1);
        LocalDate endDate = yearMonth.atEndOfMonth();
        Double total = expenseRepository.calculateTotalByUserCategoryAndDateRange(user, category, startDate, endDate);
        return total != null ? total : 0.0;
    }
    
    public List<Expense> getRecentExpensesByUser(User user) {
        return expenseRepository.findTop10ByUserOrderByDateDesc(user);
    }
    
    public List<Expense> getExpensesByCategoryAndUser(Category category, User user) {
        return expenseRepository.findByUserAndCategory(user, category);
    }
    
    public List<Expense> getExpensesByDateRangeAndUser(User user, LocalDate startDate, LocalDate endDate) {
        return expenseRepository.findByUserAndDateBetween(user, startDate, endDate);
    }
    
    public void deleteExpenseForUser(Long id, User user) {
        Expense expense = expenseRepository.findById(id).orElse(null);
        if (expense != null && expense.getUser().getId().equals(user.getId())) {
            expenseRepository.deleteById(id);
        }
    }
}

