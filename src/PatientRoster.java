public class PatientRoster {
        public static void main(String[] args) {
            // Array of 5 Patient objects
            Patient[] roster = new Patient[5];
            roster[0] = new Patient("Maria Santos", 45, 38.9, "O+", true);
            roster[1] = new Patient("Ahmad Razali", 72, 37.1, "A-", false);
            roster[2] = new Patient("Sarah Lee", 30, 36.8, "AB+", false);
            roster[3] = new Patient("John Doe", 55, 40.1, "O-", true);
            roster[4] = new Patient("Emma Smith", 60, 39.6, "B+", true);

            double highestTemp = 0.0;
            String patientWithHighestTemp = "";
            int highRiskCount = 0;

            System.out.println("=== WARD ROSTER ===");
            for (int i = 0; i < roster.length; i++) {
                roster[i].printSummary();

                // Find highest temperature
                if (roster[i].temperatureC > highestTemp) {
                    highestTemp = roster[i].temperatureC;
                    patientWithHighestTemp = roster[i].name;
                }

                // Count HIGH risk
                if (roster[i].assessRisk().equals("HIGH")) {
                    highRiskCount++;
                }
            }

            System.out.println("=== WARD STATISTICS ===");
            System.out.println("Highest Temp: " + highestTemp + "°C (" + patientWithHighestTemp + ")");
            System.out.println("Total HIGH Risk Patients: " + highRiskCount);
        }
    }

