package com.expensetracker.controller;

import com.expensetracker.model.User;
import com.expensetracker.service.UserService;
import com.expensetracker.service.ExpenseService;
import com.expensetracker.service.IncomeService;
import com.expensetracker.service.BudgetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
public class ProfileController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private ExpenseService expenseService;
    
    @Autowired
    private IncomeService incomeService;
    
    @Autowired
    private BudgetService budgetService;
    
    @GetMapping("/profile")
    public String showProfile(Authentication authentication, Model model) {
        String username = authentication.getName();
        User user = userService.findByUsername(username);
        
        if (user == null) {
            // User is authenticated but not registered in database
            return "redirect:/register?error=User account not found. Please register.";
        }
        
        // Get current month statistics
        LocalDate now = LocalDate.now();
        int currentYear = now.getYear();
        int currentMonth = now.getMonthValue();
        
        Double monthlyExpenses = expenseService.calculateMonthlyTotalByUser(user, currentYear, currentMonth);
        Double monthlyIncome = incomeService.calculateMonthlyIncomeByUser(user, currentYear, currentMonth);
        
        model.addAttribute("user", user);
        model.addAttribute("expenseCount", user.getExpenses().size());
        model.addAttribute("incomeCount", user.getIncomes().size());
        model.addAttribute("budgetCount", user.getBudgets().size());
        model.addAttribute("monthlyExpenses", monthlyExpenses);
        model.addAttribute("monthlyIncome", monthlyIncome);
        model.addAttribute("monthlyBalance", monthlyIncome - monthlyExpenses);
        
        return "profile";
    }
    
    @PostMapping("/profile/update")
    public String updateProfile(Authentication authentication,
                               @RequestParam String fullName,
                               @RequestParam String email,
                               @RequestParam(required = false) String phone,
                               Model model) {
        String username = authentication.getName();
        User user = userService.findByUsername(username);
        
        user.setFullName(fullName);
        user.setEmail(email);
        user.setPhone(phone);
        
        userService.updateUser(user);
        
        // Reload statistics
        LocalDate now = LocalDate.now();
        int currentYear = now.getYear();
        int currentMonth = now.getMonthValue();
        
        Double monthlyExpenses = expenseService.calculateMonthlyTotalByUser(user, currentYear, currentMonth);
        Double monthlyIncome = incomeService.calculateMonthlyIncomeByUser(user, currentYear, currentMonth);
        
        model.addAttribute("success", "Profile updated successfully");
        model.addAttribute("user", user);
        model.addAttribute("expenseCount", user.getExpenses().size());
        model.addAttribute("incomeCount", user.getIncomes().size());
        model.addAttribute("budgetCount", user.getBudgets().size());
        model.addAttribute("monthlyExpenses", monthlyExpenses);
        model.addAttribute("monthlyIncome", monthlyIncome);
        model.addAttribute("monthlyBalance", monthlyIncome - monthlyExpenses);
        
        return "profile";
    }
}
