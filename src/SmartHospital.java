import java.util.ArrayList;
import java.util.List;

public class SmartHospital {

    private List<AdmissionObserver> observers = new ArrayList<>();
    private RiskCalculationStrategy strategy;

    public SmartHospital(RiskCalculationStrategy strategy) {
        this.strategy = strategy;
    }

    public void addObserver(AdmissionObserver observer) {
        observers.add(observer);
    }

    public void admitPatient(String patientName,
                             double temperature,
                             int age) {

        int riskScore = strategy.calculateRisk(temperature, age);

        System.out.println("Admitting: " + patientName);

        for (AdmissionObserver observer : observers) {
            observer.onPatientAdmitted(patientName, riskScore);
        }
    }
}
