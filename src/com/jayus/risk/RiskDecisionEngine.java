package com.jayus.risk;

import com.jayus.risk.enums.Decision;

public class RiskDecisionEngine {
    public Decision decide(int estimateMinutes, int actualMinutes) {
        if (actualMinutes < 0) {
            throw new IllegalArgumentException("actualMinutes cannot be negative");
        }
        if (estimateMinutes <= 0) {
            throw new IllegalArgumentException("estimateMinutes must be greater than 0");
        }
        double minMinutes = 0.7 * estimateMinutes;
        double maxMinutes = 1.7 * estimateMinutes;
        if (actualMinutes >= minMinutes && actualMinutes <= maxMinutes) {
            return Decision.APPROVE;
        } else if (actualMinutes < minMinutes) {
            return Decision.REJECT;
        } else {
            return Decision.REVIEW;
        }
    }
}


