package com.expensetracker.controller;

import com.expensetracker.model.Category;
import com.expensetracker.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/reports")
public class ReportController {
    
    @Autowired
    private ExpenseService expenseService;
    
    @GetMapping
    public String reports(Model model) {
        LocalDate now = LocalDate.now();
        int currentYear = now.getYear();
        int currentMonth = now.getMonthValue();
        
        // Calculate category-wise totals for current month
        Map<Category, Double> categoryTotals = new HashMap<>();
        for (Category category : Category.values()) {
            Double total = expenseService.calculateCategoryTotal(category, currentYear, currentMonth);
            categoryTotals.put(category, total);
        }
        
        Double monthlyTotal = expenseService.calculateMonthlyTotal(currentYear, currentMonth);
        
        model.addAttribute("categoryTotals", categoryTotals);
        model.addAttribute("monthlyTotal", monthlyTotal);
        model.addAttribute("currentMonth", now.getMonth().name());
        model.addAttribute("currentYear", currentYear);
        model.addAttribute("categories", Category.values());
        
        return "reports";
    }
}
