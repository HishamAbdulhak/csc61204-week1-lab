import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PatientAdmissionV2Test {

    @Test
    public void testDifferentStrategies() {

        PatientAdmissionV2 standard =
                new PatientAdmissionV2(new StandardRiskStrategy());

        PatientAdmissionV2 conservative =
                new PatientAdmissionV2(new ConservativeRiskStrategy());

        int score1 = standard.calculateRiskScore(38.7, 62);
        int score2 = conservative.calculateRiskScore(38.7, 62);

        assertNotEquals(score1, score2);
    }

    @Test
    public void testStrategySwap() {

        PatientAdmissionV2 patient =
                new PatientAdmissionV2(new StandardRiskStrategy());

        int standardScore = patient.calculateRiskScore(38.7, 62);

        patient.setStrategy(new ConservativeRiskStrategy());

        int conservativeScore = patient.calculateRiskScore(38.7, 62);

        assertNotEquals(standardScore, conservativeScore);
    }

    @Test
    public void testPediatricStrategy() {

        PatientAdmissionV2 patient =
                new PatientAdmissionV2(new PediatricRiskStrategy());

        int score = patient.calculateRiskScore(38.5, 10);

        assertEquals(60, score);
    }
}