package com.jayus.risk;

import com.jayus.risk.enums.Decision;

public class RiskDecisionEngine {
    public Decision decide(int estimateMinutes, int actualMinutes) {
        if(actualMinutes<0){
            throw new IllegalArgumentException("actualMinutes cannot be negative");
        }
        if(estimateMinutes<=0){
            throw new IllegalArgumentException("estimateMinutes cannot be negative");
        }
        double T_min = 0.7 * estimateMinutes;
        double T_max = 1.7 * estimateMinutes;
        if (actualMinutes >= T_min && actualMinutes <= T_max) {
            return Decision.APPROVE;
        } else if (actualMinutes < T_min) {
            return Decision.REJECT;
        } else {
            return Decision.REVIEW;
        }
    }
}


