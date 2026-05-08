public class PatientReportDemo {
    public static void main(String[] args) {

        PatientReportFormatter formatter = new PatientReportFormatter();
        ReportFileSaver saver = new ReportFileSaver();
        AuditLogger logger = new AuditLogger();

        // Change between EmailNotifier and SmsNotifier easily
        Notifier notifier = new EmailNotifier();
        // Notifier notifier = new SmsNotifier();

        String report = formatter.format("Maria Santos", 80);

        saver.save(report, "report_001.txt");
        notifier.send(report, "doctor@meditrack.com");
        logger.log("Report generated for Maria Santos");
    }
}