package org.example.expensereembersement.model;

public class Expense {

    private int id;
    private double amount;
    private String category;
    private String status;
    private int submittedBy;
    private Integer approvedBy;
     public Expense(){

     }

    public int getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getStatus() {
        return status;
    }

    public int getSubmittedBy() {
        return submittedBy;
    }

    public Integer getApprovedBy() {
        return approvedBy;
    }


    public void setId(int id) {
        this.id = id;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setSubmittedBy(int submittedBy) {
        this.submittedBy = submittedBy;
    }

    public void setApprovedBy(Integer approvedBy) {
        this.approvedBy = approvedBy;
    }
}