package com.jayus.risk;

import com.jayus.risk.enums.Decision;

public class RiskDecisionEngine {
    private final double lower;
    private final double upper;

    public RiskDecisionEngine(double lower, double upper) {
        //Validate parameters
        if (lower <= 0 || upper <= 0 || lower > upper||!Double.isFinite(lower)||!Double.isFinite(upper)) {
            throw new IllegalArgumentException(
                    "Ratios must satisfy 0 < lower <= upper"
            );
        }
        this.lower = lower;
        this.upper = upper;
    }

    public Decision decide(int estimateMinutes, int actualMinutes) {
        if (actualMinutes < 0) {
            throw new IllegalArgumentException("actualMinutes cannot be negative");
        }
        if (estimateMinutes <= 0) {
            throw new IllegalArgumentException("estimateMinutes must be greater than 0");
        }
        double minMinutes = lower * estimateMinutes;
        double maxMinutes = upper * estimateMinutes;
        if (actualMinutes >= minMinutes && actualMinutes <= maxMinutes) {
            return Decision.APPROVE;
        } else if (actualMinutes < minMinutes) {
            return Decision.REJECT;
        } else {
            return Decision.REVIEW;
        }
    }
}


