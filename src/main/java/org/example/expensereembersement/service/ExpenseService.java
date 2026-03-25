package org.example.expensereembersement.service;

import org.example.expensereembersement.dao.ExpenseDAO;
import org.example.expensereembersement.model.Expense;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ExpenseService {

    private final ExpenseDAO dao;

    public ExpenseService(ExpenseDAO dao) {
        this.dao = dao;
    }

    public void submitExpense(Expense exp) throws Exception {

        if (exp.getAmount() <= 0) {
            throw new Exception("Amount must be > 0");
        }

        double limit = dao.getCategoryLimit(exp.getCategory());

        if (exp.getAmount() > limit) {
            throw new Exception("Exceeds category limit");
        }

        dao.saveExpense(exp);
    }

    public void approveReject(int id, int approverId, String status) throws Exception {

        Expense exp = dao.getExpenseById(id);

        if (exp.getSubmittedBy() == approverId) {
            throw new Exception("Cannot approve own expense");
        }

        dao.updateStatus(id, status, approverId);
    }

    public List<Expense> getAllExpenses() throws Exception {
        return dao.getAllExpenses();
    }
}