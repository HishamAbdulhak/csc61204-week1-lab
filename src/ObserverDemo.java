public class ObserverDemo {

    public static void main(String[] args) {

        Hospital hospital = new Hospital("MediTrack Central");

        DoctorNotifier doctor = new DoctorNotifier("Dr. Lim");
        BillingNotifier billing = new BillingNotifier();
        AuditNotifier audit = new AuditNotifier();
        WardNurseNotifier nurse = new WardNurseNotifier();
        UrgentOnlyDoctorNotifier urgentDoctor =
                new UrgentOnlyDoctorNotifier("Dr. Tan");

        hospital.addObserver(doctor);
        hospital.addObserver(billing);
        hospital.addObserver(audit);
        hospital.addObserver(nurse);
        hospital.addObserver(urgentDoctor);

        hospital.admitPatient("Maria Santos", 80);

        System.out.println();

        hospital.removeObserver(nurse);

        hospital.admitPatient("Ahmad Razali", 25);
    }
}