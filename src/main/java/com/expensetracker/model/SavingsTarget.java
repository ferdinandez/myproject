package com.expensetracker.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * SavingsTarget entity representing a savings goal.
 */
public class SavingsTarget {
    private int id;
    private int userId;
    private String name;
    private double targetAmount;
    private double currentAmount;
    private LocalDate deadline;
    private LocalDateTime createdAt;
    
    // Constructors
    public SavingsTarget() {
        this.currentAmount = 0.0;
        this.createdAt = LocalDateTime.now();
    }
    
    public SavingsTarget(int userId, String name, double targetAmount, LocalDate deadline) {
        this();
        this.userId = userId;
        this.name = name;
        this.targetAmount = targetAmount;
        this.deadline = deadline;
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
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public double getTargetAmount() {
        return targetAmount;
    }
    
    public void setTargetAmount(double targetAmount) {
        this.targetAmount = targetAmount;
    }
    
    public double getCurrentAmount() {
        return currentAmount;
    }
    
    public void setCurrentAmount(double currentAmount) {
        this.currentAmount = currentAmount;
    }
    
    public LocalDate getDeadline() {
        return deadline;
    }
    
    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    /**
     * Calculate progress percentage.
     * @return progress percentage (0-100+)
     */
    public double getProgressPercentage() {
        if (targetAmount <= 0) {
            return 0.0;
        }
        return Math.round((currentAmount / targetAmount) * 1000.0) / 10.0;
    }
    
    /**
     * Get remaining amount to reach target.
     * @return remaining amount
     */
    public double getRemainingAmount() {
        return Math.max(0, targetAmount - currentAmount);
    }
    
    /**
     * Check if target is achieved.
     * @return true if current amount >= target amount
     */
    public boolean isAchieved() {
        return currentAmount >= targetAmount;
    }
    
    /**
     * Check if deadline has passed.
     * @return true if deadline is before today
     */
    public boolean isExpired() {
        return deadline.isBefore(LocalDate.now());
    }
    
    @Override
    public String toString() {
        return "SavingsTarget{" +
                "id=" + id +
                ", userId=" + userId +
                ", name='" + name + '\'' +
                ", targetAmount=" + targetAmount +
                ", currentAmount=" + currentAmount +
                ", deadline=" + deadline +
                ", progress=" + getProgressPercentage() + "%" +
                '}';
    }
}
