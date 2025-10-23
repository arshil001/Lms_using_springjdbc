package com.substring.database.entity;

import java.time.LocalDate;

public class IssueBook {
    private int ibId;
    private int bookId;
    private int userId;
    private LocalDate issueDate;
    private LocalDate submitDate;
    private int issueForDay;
    private int totalAmmount;
    private int penalty;
    private boolean returned=false;

    public int getIbId() {
        return ibId;
    }

    public void setIbId(int ibId) {
        this.ibId = ibId;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public LocalDate getSubmitDate() {
        return submitDate;
    }

    public void setSubmitDate(LocalDate submitDate) {
        this.submitDate = submitDate;
    }

    public int getIssueForDay() {
        return issueForDay;
    }

    public void setIssueForDay(int issueForDay) {
        this.issueForDay = issueForDay;
    }

    public int getTotalAmmount() {
        return totalAmmount;
    }

    public void setTotalAmmount(int totalAmmount) {
        this.totalAmmount = totalAmmount;
    }

    public int getPenalty() {
        return penalty;
    }

    public void setPenalty(int penalty) {
        this.penalty = penalty;
    }

    public boolean isReturned() {
        return returned;
    }

    public void setReturned(boolean returned) {
        this.returned = returned;
    }
}
