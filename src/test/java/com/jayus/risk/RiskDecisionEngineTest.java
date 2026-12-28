package com.jayus.risk;

import com.jayus.risk.enums.Decision;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class RiskDecisionEngineTest {

    @ParameterizedTest
    @CsvSource({
            "100, 0, REJECT",
            "100, 69, REJECT",
            "100, 70, APPROVE",
            "100, 71, APPROVE",
            "100, 100, APPROVE",
            "100, 169, APPROVE",
            "100, 170, APPROVE",
            "100, 171, REVIEW"
    })
    void testDecide(int estimateMinutes, int actualMinutes, Decision expected) {
        RiskDecisionEngine engine = new RiskDecisionEngine(0.7, 1.7);

        Decision result = engine.decide(estimateMinutes, actualMinutes);

        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvSource({
            "100, -1",
            "-1, 100",
            "0, 100"
    })
    void testInvalidMinutes(int estimateMinutes, int actualMinutes) {
        RiskDecisionEngine engine = new RiskDecisionEngine(0.7, 1.7);

        assertThrows(IllegalArgumentException.class, () ->
            engine.decide(estimateMinutes, actualMinutes)
        );
    }


    @ParameterizedTest
    @CsvSource({
            "0.7, 1.7",
            "0.7, 0.7"
    })
    void testValidRatios(double lower, double upper) {
        assertDoesNotThrow(() ->
            new RiskDecisionEngine(lower, upper)
        );
    }

    @ParameterizedTest
    @CsvSource({
            "-0.7, 1.7",
            "0, 1.7",
            "1.7, 0.7",
            "NaN, 1.7",
            "0.7, Infinity"
    })
    void testInvalidRatios(double lower, double upper) {
        assertThrows(IllegalArgumentException.class, () ->
            new RiskDecisionEngine(lower, upper)
        );
    }


}
