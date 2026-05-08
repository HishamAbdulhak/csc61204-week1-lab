import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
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

    @Test
    void calculateRiskScore(){
        assertEquals(50, admission.calculateRiskScore(39.5, 20));
        assertEquals(80, admission.calculateRiskScore(39.5, 65));
    }

    @Test
    void isValidPatientName(){
        assertTrue(admission.isValidPatientName("Lorem ipsum dolor sit amet, consectetuer adipiscing elit. Aenean commodo ligula eget dolor. Aenean m"));
    }

    @Test
    void isValidPatientName_101(){
        assertTrue(admission.isValidPatientName("Lorem ipsum dolor sit amet, consectetuer adipiscing elit. Aenean commodo ligula eget dolor. Aenean m."));
    }

    @Test
    void testEligibleByAgeOnly() {
        assertTrue(PatientAdmission.isEligibleForPriorityCare(70, false));
    }

    @Test
    void testEligibleByConditionOnly() {
        assertTrue(PatientAdmission.isEligibleForPriorityCare(40, true));
    }

    @Test
    void testEligibleByBoth() {
        assertTrue(PatientAdmission.isEligibleForPriorityCare(80, true));
    }

    @Test
    void testNotEligible() {
        assertFalse(PatientAdmission.isEligibleForPriorityCare(30, false));
    }
}

