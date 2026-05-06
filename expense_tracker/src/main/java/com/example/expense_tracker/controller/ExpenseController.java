package com.example.expense_tracker.controller;

import com.example.expense_tracker.entity.Expense;
import com.example.expense_tracker.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/expense")
public class ExpenseController {

    @Autowired
    private ExpenseService service;

    @PostMapping("/add")
    public Expense addExpense(@RequestBody Expense expense) {
        return service.saveExpense(expense);
    }

    @GetMapping("/user/{userId}")
    public List<Expense> getByUser(@PathVariable Long userId) {
        return service.getByUser(userId);
    }

    

    @DeleteMapping("/delete/{id}")
    public String deleteExpense(@PathVariable Long id) {
        service.deleteExpense(id);
        return "Deleted Successfully";
    }
    @GetMapping("/total/{userId}")
public Double getTotal(@PathVariable Long userId) {
    return service.getTotalExpense(userId);
}

    @PutMapping("/update/{id}")
    public Expense updateExpense(@PathVariable Long id,
                                 @RequestBody Expense expense) {
        return service.updateExpense(id, expense);
    }
    @GetMapping("/highest/{userId}")
public Expense highest(@PathVariable Long userId) {
    return service.getHighestExpense(userId);
}
@GetMapping("/lowest/{userId}")
public Expense lowest(@PathVariable Long userId) {
    return service.getLowestExpense(userId);
}

@GetMapping("/all")
public List<Expense> getAllExpenses() {
    return service.getAllExpenses();
}
}