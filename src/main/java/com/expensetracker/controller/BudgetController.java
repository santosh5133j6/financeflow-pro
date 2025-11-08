package com.expensetracker.controller;

import com.expensetracker.model.Budget;
import com.expensetracker.model.Category;
import com.expensetracker.model.User;
import com.expensetracker.service.BudgetService;
import com.expensetracker.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/budgets")
public class BudgetController {
    
    @Autowired
    private BudgetService budgetService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping
    public String listBudgets(Model model, Authentication authentication) {
        User user = userService.findByUsername(authentication.getName());
        List<Budget> budgets = budgetService.getBudgetsByUser(user);
        model.addAttribute("budgets", budgets);
        model.addAttribute("budget", new Budget());
        model.addAttribute("categories", Category.values());
        return "budgets";
    }
    
    @PostMapping("/add")
    public String addBudget(@ModelAttribute Budget budget, Authentication authentication) {
        User user = userService.findByUsername(authentication.getName());
        if (user == null) {
            throw new RuntimeException("User not found: " + authentication.getName());
        }
        budget.setUser(user);
        budgetService.saveBudget(budget);
        return "redirect:/budgets";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteBudget(@PathVariable Long id, Authentication authentication) {
        User user = userService.findByUsername(authentication.getName());
        budgetService.deleteBudgetForUser(id, user);
        return "redirect:/budgets";
    }
    
    @PostMapping("/update/{id}")
    public String updateBudget(@PathVariable Long id, @RequestParam Double monthlyLimit, Authentication authentication) {
        User user = userService.findByUsername(authentication.getName());
        budgetService.updateBudgetForUser(id, monthlyLimit, user);
        return "redirect:/budgets";
    }
}
