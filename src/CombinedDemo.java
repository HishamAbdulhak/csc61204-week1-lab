public class CombinedDemo {

    public static void main(String[] args) {

        SmartHospital hospital =
                new SmartHospital(new ConservativeRiskStrategy());

        hospital.addObserver(new DoctorNotifier("Dr. Lim"));
        hospital.addObserver(new BillingNotifier());
        hospital.addObserver(new AuditNotifier());

        hospital.admitPatient("Maria Santos", 38.7, 62);
    }
}
