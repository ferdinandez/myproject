package com.expensetracker.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Budget entity representing a spending limit for a category.
 */
public class Budget {
    private int id;
    private int userId;
    private String category;
    private double limitAmount;
    private LocalDate periodStart;
    private LocalDate periodEnd;
    private LocalDateTime createdAt;
    
    // Constructors
    public Budget() {
        this.createdAt = LocalDateTime.now();
    }
    
    public Budget(int userId, String category, double limitAmount, 
                 LocalDate periodStart, LocalDate periodEnd) {
        this();
        this.userId = userId;
        this.category = category;
        this.limitAmount = limitAmount;
        this.periodStart = periodStart;
        this.periodEnd = periodEnd;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public int getUserId() {
        return userId;
    }
    
    public void setUserId(int userId) {
        this.userId = userId;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public double getLimitAmount() {
        return limitAmount;
    }
    
    public void setLimitAmount(double limitAmount) {
        this.limitAmount = limitAmount;
    }
    
    public LocalDate getPeriodStart() {
        return periodStart;
    }
    
    public void setPeriodStart(LocalDate periodStart) {
        this.periodStart = periodStart;
    }
    
    public LocalDate getPeriodEnd() {
        return periodEnd;
    }
    
    public void setPeriodEnd(LocalDate periodEnd) {
        this.periodEnd = periodEnd;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    @Override
    public String toString() {
        return "Budget{" +
                "id=" + id +
                ", userId=" + userId +
                ", category='" + category + '\'' +
                ", limitAmount=" + limitAmount +
                ", periodStart=" + periodStart +
                ", periodEnd=" + periodEnd +
                '}';
    }
}
