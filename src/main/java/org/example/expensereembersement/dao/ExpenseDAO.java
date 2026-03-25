package org.example.expensereembersement.dao;
import org.example.expensereembersement.model.Expense;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.*;
@Repository
public class ExpenseDAO {
    private Connection con;

    public ExpenseDAO(Connection con) {
        this.con = con;
    }

    public void saveExpense(Expense exp) throws Exception {
        String query = "INSERT INTO expenses(amount, category, status, submitted_by) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setDouble(1, exp.getAmount());
        ps.setString(2, exp.getCategory());
        ps.setString(3, "PENDING");
        ps.setInt(4, exp.getSubmittedBy());
        ps.executeUpdate();
    }

    public Expense getExpenseById(int id) throws Exception {
        String query = "SELECT * FROM expenses WHERE id=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            Expense e = new Expense();
            e.setId(rs.getInt("id"));
            e.setAmount(rs.getDouble("amount"));
            e.setSubmittedBy(rs.getInt("submitted_by"));
            return e;
        }
        return null;
    }

    public void updateStatus(int id, String status, int approverId) throws Exception {
        String query = "UPDATE expenses SET status=?, approved_by=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, status);
        ps.setInt(2, approverId);
        ps.setInt(3, id);
        ps.executeUpdate();
    }

    public List<Expense> getAllExpenses() throws Exception {
        List<Expense> list = new ArrayList<>();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM expenses");

        while (rs.next()) {
            Expense e = new Expense();
            e.setId(rs.getInt("id"));
            e.setAmount(rs.getDouble("amount"));
            e.setCategory(rs.getString("category"));
            e.setStatus(rs.getString("status"));
            list.add(e);
        }
        return list;
    }

    public double getCategoryLimit(String category) throws Exception {
        String query = "SELECT max_amount FROM category_limits WHERE category=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, category);

        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return rs.getDouble("max_amount");
        }
        return 0;
    }


}
