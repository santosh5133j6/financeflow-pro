package com.expensetracker.controller;

import com.expensetracker.model.Income;
import com.expensetracker.model.User;
import com.expensetracker.service.IncomeService;
import com.expensetracker.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/incomes")
public class IncomeController {
    
    @Autowired
    private IncomeService incomeService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping
    public String listIncomes(Model model, Authentication authentication) {
        User user = userService.findByUsername(authentication.getName());
        List<Income> incomes = incomeService.getIncomesByUser(user);
        model.addAttribute("incomes", incomes);
        model.addAttribute("income", new Income());
        return "incomes";
    }
    
    @PostMapping("/add")
    public String addIncome(@ModelAttribute Income income, Authentication authentication) {
        if (income.getDate() == null) {
            income.setDate(LocalDate.now());
        }
        User user = userService.findByUsername(authentication.getName());
        if (user == null) {
            throw new RuntimeException("User not found: " + authentication.getName());
        }
        income.setUser(user);
        incomeService.addIncome(income);
        return "redirect:/incomes";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteIncome(@PathVariable Long id, Authentication authentication) {
        User user = userService.findByUsername(authentication.getName());
        incomeService.deleteIncomeForUser(id, user);
        return "redirect:/incomes";
    }
}
