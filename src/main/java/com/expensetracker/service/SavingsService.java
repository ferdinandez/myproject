package com.expensetracker.service;

import com.expensetracker.dao.SavingsDAO;
import com.expensetracker.model.SavingsTarget;

import java.time.LocalDate;
import java.util.List;
import java.util.logging.Logger;

/**
 * Service for savings target management and progress tracking.
 */
public class SavingsService {
    private static final Logger LOGGER = Logger.getLogger(SavingsService.class.getName());
    private final SavingsDAO savingsDAO;
    
    public SavingsService() {
        this.savingsDAO = new SavingsDAO();
    }
    
    /**
     * Create new savings target with validation.
     */
    public int createSavingsTarget(SavingsTarget target) {
        // Validate target amount
        if (target.getTargetAmount() <= 0) {
            LOGGER.warning("Invalid target amount");
            return -1;
        }
        
        // Validate name
        if (target.getName() == null || target.getName().trim().isEmpty() || 
            target.getName().length() > 100) {
            LOGGER.warning("Invalid savings target name");
            return -1;
        }
        
        // Validate deadline
        if (target.getDeadline().isBefore(LocalDate.now())) {
            LOGGER.warning("Deadline cannot be in the past");
            return -1;
        }
        
        return savingsDAO.insert(target);
    }
    
    /**
     * Update savings target.
     */
    public boolean updateSavingsTarget(SavingsTarget target) {
        return savingsDAO.update(target);
    }
    
    /**
     * Delete savings target.
     */
    public boolean deleteSavingsTarget(int targetId) {
        return savingsDAO.delete(targetId);
    }
    
    /**
     * Get savings target by ID.
     */
    public SavingsTarget getSavingsTargetById(int targetId) {
        return savingsDAO.findById(targetId);
    }
    
    /**
     * Get all savings targets for user.
     */
    public List<SavingsTarget> getSavingsTargetsByUser(int userId) {
        return savingsDAO.findByUserId(userId);
    }
    
    /**
     * Get active savings targets (not achieved and not expired).
     */
    public List<SavingsTarget> getActiveTargets(int userId) {
        return savingsDAO.findActiveTargets(userId);
    }
    
    /**
     * Update progress by adding contribution.
     */
    public boolean updateProgress(int targetId, double contributionAmount) {
        if (contributionAmount <= 0) {
            LOGGER.warning("Contribution amount must be positive");
            return false;
        }
        
        SavingsTarget target = savingsDAO.findById(targetId);
        if (target == null) {
            LOGGER.warning("Savings target not found: " + targetId);
            return false;
        }
        
        double newAmount = target.getCurrentAmount() + contributionAmount;
        boolean updated = savingsDAO.updateCurrentAmount(targetId, newAmount);
        
        if (updated) {
            LOGGER.info(String.format("Updated savings target %d: added $%.2f, new total: $%.2f",
                targetId, contributionAmount, newAmount));
            
            // Check if target achieved
            if (newAmount >= target.getTargetAmount()) {
                LOGGER.info("Savings target achieved: " + target.getName());
            }
        }
        
        return updated;
    }
    
    /**
     * Calculate progress percentage for a target.
     */
    public double calculateProgress(SavingsTarget target) {
        return target.getProgressPercentage();
    }
    
    /**
     * Get savings summary for user.
     */
    public SavingsSummary getSavingsSummary(int userId) {
        List<SavingsTarget> allTargets = savingsDAO.findByUserId(userId);
        
        int totalTargets = allTargets.size();
        int activeTargets = 0;
        int achievedTargets = 0;
        int expiredTargets = 0;
        double totalTargetAmount = 0;
        double totalSavedAmount = 0;
        
        for (SavingsTarget target : allTargets) {
            totalTargetAmount += target.getTargetAmount();
            totalSavedAmount += target.getCurrentAmount();
            
            if (target.isAchieved()) {
                achievedTargets++;
            } else if (target.isExpired()) {
                expiredTargets++;
            } else {
                activeTargets++;
            }
        }
        
        return new SavingsSummary(totalTargets, activeTargets, achievedTargets, 
                                 expiredTargets, totalTargetAmount, totalSavedAmount);
    }
    
    /**
     * Savings summary data class.
     */
    public static class SavingsSummary {
        private final int totalTargets;
        private final int activeTargets;
        private final int achievedTargets;
        private final int expiredTargets;
        private final double totalTargetAmount;
        private final double totalSavedAmount;
        
        public SavingsSummary(int totalTargets, int activeTargets, int achievedTargets,
                            int expiredTargets, double totalTargetAmount, double totalSavedAmount) {
            this.totalTargets = totalTargets;
            this.activeTargets = activeTargets;
            this.achievedTargets = achievedTargets;
            this.expiredTargets = expiredTargets;
            this.totalTargetAmount = totalTargetAmount;
            this.totalSavedAmount = totalSavedAmount;
        }
        
        public int getTotalTargets() { return totalTargets; }
        public int getActiveTargets() { return activeTargets; }
        public int getAchievedTargets() { return achievedTargets; }
        public int getExpiredTargets() { return expiredTargets; }
        public double getTotalTargetAmount() { return totalTargetAmount; }
        public double getTotalSavedAmount() { return totalSavedAmount; }
        
        public double getOverallProgress() {
            if (totalTargetAmount <= 0) return 0;
            return (totalSavedAmount / totalTargetAmount) * 100.0;
        }
    }
}
