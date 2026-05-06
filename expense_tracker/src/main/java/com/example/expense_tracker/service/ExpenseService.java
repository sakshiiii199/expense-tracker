package com.example.expense_tracker.service;

import com.example.expense_tracker.entity.Expense;
import com.example.expense_tracker.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository repo;

    public Expense saveExpense(Expense expense) {
        return repo.save(expense);
    }

    public List<Expense> getByUser(Long userId) {
        return repo.findByUserId(userId);
    }

    public void deleteExpense(Long id) {
        repo.deleteById(id);
    }

    public Expense updateExpense(Long id, Expense expense) {
        Expense old = repo.findById(id).orElseThrow();

        old.setTitle(expense.getTitle());
        old.setAmount(expense.getAmount());
        old.setCategory(expense.getCategory());
        old.setDate(expense.getDate());

        return repo.save(old);
    }

    public Double getTotalExpense(Long userId) {
    List<Expense> expenses = repo.findByUserId(userId);

    double total = 0;

    for (Expense e : expenses) {
        total += e.getAmount();
    }

    return total;
}
public Expense getHighestExpense(Long userId) {
    List<Expense> list = repo.findByUserId(userId);

    Expense highest = list.get(0);

    for (Expense e : list) {
        if (e.getAmount() > highest.getAmount()) {
            highest = e;
        }
    }

    return highest;
}
public Expense getLowestExpense(Long userId) {
    List<Expense> list = repo.findByUserId(userId);

    Expense lowest = list.get(0);

    for (Expense e : list) {
        if (e.getAmount() < lowest.getAmount()) {
            lowest = e;
        }
    }

    return lowest;
}

public List<Expense> getAllExpenses() {
    return repo.findAll();
}
}