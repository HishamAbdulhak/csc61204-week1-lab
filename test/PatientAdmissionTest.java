import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class PatientAdmissionTest {

    private PatientAdmission admission;

    @BeforeEach
    void setUp() {
        admission = new PatientAdmission();
    }

    // --- calculateRiskScore tests ---

    @Test
    void calculateRiskScore_highTempElderlyPatient_returnsHighScore() {
        int score = admission.calculateRiskScore(40.0, 70);
        assertEquals(80, score);
    }

    @Test
    void calculateRiskScore_normalTempYoungPatient_returnsZero() {
        int score = admission.calculateRiskScore(36.5, 25);
        assertEquals(0, score);
    }

    @Test
    void calculateRiskScore_elevatedTempMiddleAge_returnsMediumScore() {
        int score = admission.calculateRiskScore(38.0, 55);
        assertEquals(40, score);
    }

    // --- getAdmissionPriority tests ---

    @Test
    void getAdmissionPriority_scoreAbove70_returnsUrgent() {
        assertEquals("URGENT", admission.getAdmissionPriority(80));
    }

    @Test
    void getAdmissionPriority_scoreBetween30And70_returnsModerate() {
        assertEquals("MODERATE", admission.getAdmissionPriority(40));
    }

    @Test
    void getAdmissionPriority_scoreBelow30_returnsRoutine() {
        assertEquals("ROUTINE", admission.getAdmissionPriority(10));
    }

    // --- isValidPatientName tests ---

    @Test
    void isValidPatientName_validName_returnsTrue() {
        assertTrue(admission.isValidPatientName("Maria Santos"));
    }

    @Test
    void isValidPatientName_nullName_returnsFalse() {
        assertFalse(admission.isValidPatientName(null));
    }

    @Test
    void isValidPatientName_emptyString_returnsFalse() {
        assertFalse(admission.isValidPatientName(""));
    }
    // --- Task 2 Intermediate: Boundary Tests ---
    @Test
    void calculateRiskScore_tempExactlyOnBoundary_returns50() {
        // Temperature exactly 39.5, age 30 (no age points)
        assertEquals(50, admission.calculateRiskScore(39.5, 30));
    }

    @Test
    void calculateRiskScore_ageExactly65_returns30() {
        // Normal temperature (no temp points), age exactly 65
        assertEquals(30, admission.calculateRiskScore(36.0, 65));
    }

    @Test
    void isValidPatientName_exactly100Chars_returnsTrue() {
        assertTrue(admission.isValidPatientName("A".repeat(100)));
    }

    @Test
    void isValidPatientName_exactly101Chars_returnsFalse() {
        assertFalse(admission.isValidPatientName("A".repeat(101)));
    }
    //Task 2 Challenge: TDD Tests (All 4 Branches)
    @Test
    void isEligibleForPriorityCare_elderlyWithChronic_returnsTrue() {
        assertTrue(admission.isEligibleForPriorityCare(70, true)); // Age Yes, Chronic Yes
    }

    @Test
    void isEligibleForPriorityCare_elderlyNoChronic_returnsTrue() {
        assertTrue(admission.isEligibleForPriorityCare(65, false)); // Age Yes, Chronic No
    }

    @Test
    void isEligibleForPriorityCare_youngWithChronic_returnsTrue() {
        assertTrue(admission.isEligibleForPriorityCare(30, true)); // Age No, Chronic Yes
    }

    @Test
    void isEligibleForPriorityCare_youngNoChronic_returnsFalse() {
        assertFalse(admission.isEligibleForPriorityCare(30, false)); // Age No, Chronic No
    }
    @Test
    void calculateRiskScore_temperatureBelow30_throwsIllegalArgument() {
        assertThrows(IllegalArgumentException.class, () -> {
            admission.calculateRiskScore(20.0, 40);
        });
    }

    @Test
    void calculateRiskScore_temperatureAbove45_throwsIllegalArgument() {
        assertThrows(IllegalArgumentException.class, () -> {
            admission.calculateRiskScore(46.0, 40);
        });
    }
    @ParameterizedTest
    @CsvSource({
            "40.0, 70, 80",  // high temp + elderly = 50 + 30
            "38.0, 55, 40",  // moderate temp + middle age = 25 + 15
            "36.5, 25,  0",  // normal temp + young = 0 + 0
            "39.5, 30, 50",  // boundary high temp + young = 50 + 0
    })
    void calculateRiskScore_variousInputs_returnsCorrectScore(
            double temp, int age, int expectedScore) {
        assertEquals(expectedScore, admission.calculateRiskScore(temp, age));
    }
}
