package com.expensetracker.controller;

import com.expensetracker.model.Expense;
import com.expensetracker.model.User;
import com.expensetracker.service.DashboardService;
import com.expensetracker.service.ExpenseService;
import com.expensetracker.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;

@Controller
public class DashboardController {
    
    @Autowired
    private DashboardService dashboardService;
    
    @Autowired
    private ExpenseService expenseService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/")
    public String dashboard(Model model, Authentication authentication) {
        User user = userService.findByUsername(authentication.getName());
        Map<String, Object> summary = dashboardService.getDashboardSummaryForUser(user);
        List<Expense> recentExpenses = expenseService.getRecentExpensesByUser(user);
        
        model.addAttribute("summary", summary);
        model.addAttribute("recentExpenses", recentExpenses);
        model.addAttribute("user", user);
        
        return "dashboard";
    }
}
