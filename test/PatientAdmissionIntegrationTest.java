import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PatientAdmissionIntegrationTest {
    private PatientAdmission admission;

    @BeforeEach
    void setUp() { admission = new PatientAdmission(); }

    @Test
    void fullAdmissionFlow_elderlyHighFever_urgentPriority() {
        int score = admission.calculateRiskScore(40.0, 72);
        assertAll(
                () -> assertEquals(80, score),
                () -> assertEquals("URGENT", admission.getAdmissionPriority(score))
        );
    }
    @Test
    void formatPatientReport_validInput_returnsCorrectFormatAndTrims() {
        // Tests Criteria 1 & 2
        String result = admission.formatPatientReport("  John Doe  ", 40, "MODERATE");
        assertEquals("Patient: John Doe | Risk: 40 | Priority: MODERATE", result);
    }

    @Test
    void formatPatientReport_nullName_throwsException() {
        // Tests Criteria 3 (Edge Case: Null)
        assertThrows(IllegalArgumentException.class, () ->
                admission.formatPatientReport(null, 50, "URGENT"));
    }

    @Test
    void formatPatientReport_negativeScore_throwsException() {
        // Tests Criteria 4 (Edge Case: Negative)
        assertThrows(IllegalArgumentException.class, () ->
                admission.formatPatientReport("Jane", -1, "ROUTINE"));
    }

    @Test
    void formatPatientReport_invalidPriority_throwsException() {
        // Tests Criteria 5 (Edge Case: Unknown String)
        assertThrows(IllegalArgumentException.class, () ->
                admission.formatPatientReport("Jane", 20, "LOW_PRIORITY"));
    }

    @Test
    void formatPatientReport_emptyName_throwsException() {
        // Tests Criteria 3 (Edge Case: Whitespace only)
        assertThrows(IllegalArgumentException.class, () ->
                admission.formatPatientReport("   ", 10, "ROUTINE"));
    }
}