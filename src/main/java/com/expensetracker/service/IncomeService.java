package com.expensetracker.service;

import com.expensetracker.model.Income;
import com.expensetracker.model.User;
import com.expensetracker.repository.IncomeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@Service
public class IncomeService {
    
    @Autowired
    private IncomeRepository incomeRepository;
    
    public Income addIncome(Income income) {
        return incomeRepository.save(income);
    }
    
    public List<Income> getAllIncomes() {
        return incomeRepository.findAll();
    }
    
    public Income getIncomeById(Long id) {
        return incomeRepository.findById(id).orElse(null);
    }
    
    public void deleteIncome(Long id) {
        incomeRepository.deleteById(id);
    }
    
    public Double calculateMonthlyIncome(int year, int month) {
        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDate startDate = yearMonth.atDay(1);
        LocalDate endDate = yearMonth.atEndOfMonth();
        Double total = incomeRepository.calculateTotalByDateRange(startDate, endDate);
        return total != null ? total : 0.0;
    }
    
    public List<Income> getRecentIncomes() {
        return incomeRepository.findTop10ByOrderByDateDesc();
    }
    
    // User-specific methods
    public List<Income> getIncomesByUser(User user) {
        return incomeRepository.findByUser(user);
    }
    
    public Double calculateMonthlyIncomeByUser(User user, int year, int month) {
        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDate startDate = yearMonth.atDay(1);
        LocalDate endDate = yearMonth.atEndOfMonth();
        Double total = incomeRepository.calculateTotalByUserAndDateRange(user, startDate, endDate);
        return total != null ? total : 0.0;
    }
    
    public List<Income> getRecentIncomesByUser(User user) {
        return incomeRepository.findTop10ByUserOrderByDateDesc(user);
    }
    
    public void deleteIncomeForUser(Long id, User user) {
        Income income = incomeRepository.findById(id).orElse(null);
        if (income != null && income.getUser().getId().equals(user.getId())) {
            incomeRepository.deleteById(id);
        }
    }
}

