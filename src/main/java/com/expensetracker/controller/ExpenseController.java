package com.expensetracker.controller;

import com.expensetracker.model.Category;
import com.expensetracker.model.Expense;
import com.expensetracker.model.User;
import com.expensetracker.service.ExpenseService;
import com.expensetracker.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/expenses")
public class ExpenseController {
    
    @Autowired
    private ExpenseService expenseService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping
    public String listExpenses(Model model, Authentication authentication) {
        User user = userService.findByUsername(authentication.getName());
        List<Expense> expenses = expenseService.getExpensesByUser(user);
        model.addAttribute("expenses", expenses);
        model.addAttribute("expense", new Expense());
        model.addAttribute("categories", Category.values());
        return "expenses";
    }
    
    @PostMapping("/add")
    public String addExpense(@ModelAttribute Expense expense, Authentication authentication) {
        if (expense.getDate() == null) {
            expense.setDate(LocalDate.now());
        }
        User user = userService.findByUsername(authentication.getName());
        if (user == null) {
            throw new RuntimeException("User not found: " + authentication.getName());
        }
        expense.setUser(user);
        expenseService.addExpense(expense);
        return "redirect:/expenses";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteExpense(@PathVariable Long id, Authentication authentication) {
        User user = userService.findByUsername(authentication.getName());
        expenseService.deleteExpenseForUser(id, user);
        return "redirect:/expenses";
    }
    
    @GetMapping("/category/{category}")
    public String expensesByCategory(@PathVariable Category category, Model model, Authentication authentication) {
        User user = userService.findByUsername(authentication.getName());
        List<Expense> expenses = expenseService.getExpensesByCategoryAndUser(category, user);
        model.addAttribute("expenses", expenses);
        model.addAttribute("selectedCategory", category);
        model.addAttribute("categories", Category.values());
        return "expenses";
    }
}
