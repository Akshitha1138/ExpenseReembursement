package org.example.expensereembersement.controller;

import org.example.expensereembersement.model.Expense;
import org.example.expensereembersement.service.ExpenseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    private final ExpenseService service;

    public ExpenseController(ExpenseService service) {
        this.service = service;
    }

    // ✅ Only ONE method
    @PostMapping
    public String submit(@RequestBody Expense exp) throws Exception {
        service.submitExpense(exp);
        return "Submitted";
    }

    @PutMapping("/{id}")
    public String approveReject(@PathVariable int id,
                                @RequestParam int approverId,
                                @RequestParam String status) throws Exception {
        service.approveReject(id, approverId, status);
        return "Updated";
    }

    @GetMapping
    public List<Expense> getAll() throws Exception {
        return service.getAllExpenses();
    }

}
