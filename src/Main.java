import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

/** Console entry point for the Hospital / Clinic Management micro project. */
public class Main {
    private static final Scanner INPUT = new Scanner(System.in);
    private static final Hospital HOSPITAL = new Hospital("City Care Hospital");
    private static final Consultation[] DOCTORS = {
        new Consultation("C101", "Meera Rao", 500),
        new Consultation("C102", "Arjun Shah", 650)
    };
    private static final LaboratoryTest[] TESTS = {
        new LaboratoryTest("L201", "Complete Blood Count", "Hematology", 350),
        new LaboratoryTest("L202", "Blood Glucose", "Biochemistry", 200)
    };

    public static void main(String[] args) {
        seedSamplePatient();
        System.out.println("========================================");
        System.out.println("      " + HOSPITAL.getName().toUpperCase());
        System.out.println("   Hospital / Clinic Management System");
        System.out.println("========================================");
        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("Choose an option: ");
            try {
                switch (choice) {
                    case 1: registerPatient(); break;
                    case 2: listPatients(); break;
                    case 3: bookAppointment(); break;
                    case 4: addLabTest(); break;
                    case 5: printBill(); break;
                    case 6: listAppointments(); break;
                    case 0: running = false; System.out.println("Thank you. Goodbye!"); break;
                    default: System.out.println("Please choose a number from 0 to 6.");
                }
            } catch (HospitalException | IllegalArgumentException | java.time.format.DateTimeParseException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
            System.out.println();
        }
        INPUT.close();
    }

    private static void showMenu() {
        System.out.println("\n1. Register patient  2. List patients  3. Book appointment");
        System.out.println("4. Add laboratory test  5. View bill  6. List appointments  0. Exit");
    }
    private static void seedSamplePatient() {
        try { HOSPITAL.registerPatient(new Patient("P1001", "Asha Kumar", 28, "9876543210")); }
        catch (HospitalException ex) { System.out.println(ex.getMessage()); }
    }
    private static void registerPatient() throws HospitalException {
        String id = readLine("Patient ID: ");
        String name = readLine("Patient name: ");
        int age = readInt("Age: ");
        String phone = readLine("Contact number: ");
        HOSPITAL.registerPatient(new Patient(id, name, age, phone));
        System.out.println("Patient registered successfully.");
    }
    private static void listPatients() {
        System.out.println("\nRegistered patients:");
        for (Patient patient : HOSPITAL.getPatients()) System.out.println("  " + patient);
    }
    private static void bookAppointment() throws HospitalException {
        String patientId = readLine("Patient ID: ");
        System.out.println("Doctors: 1. Dr. " + DOCTORS[0].getDoctorName() + " (Rs. " + DOCTORS[0].getCharge() + ")  2. Dr. " + DOCTORS[1].getDoctorName() + " (Rs. " + DOCTORS[1].getCharge() + ")");
        int doctorChoice = readInt("Choose doctor: ");
        if (doctorChoice < 1 || doctorChoice > DOCTORS.length) throw new HospitalException("Invalid doctor selection.");
        LocalDate date = LocalDate.parse(readLine("Date (YYYY-MM-DD): "));
        LocalTime time = LocalTime.parse(readLine("Time (HH:MM, 24-hour): "));
        Appointment appointment = HOSPITAL.bookAppointment("A" + (HOSPITAL.getAppointments().size() + 1), patientId, DOCTORS[doctorChoice - 1], date, time);
        System.out.println("Appointment booked: " + appointment);
    }
    private static void addLabTest() throws HospitalException {
        String patientId = readLine("Patient ID: ");
        System.out.println("Tests: 1. " + TESTS[0].getServiceName() + " (Rs. " + TESTS[0].getCharge() + ")  2. " + TESTS[1].getServiceName() + " (Rs. " + TESTS[1].getCharge() + ")");
        int testChoice = readInt("Choose test: ");
        if (testChoice < 1 || testChoice > TESTS.length) throw new HospitalException("Invalid test selection.");
        HOSPITAL.addLabTest(patientId, TESTS[testChoice - 1]);
        System.out.println("Laboratory test added to the patient's record.");
    }
    private static void printBill() throws HospitalException {
        String patientId = readLine("Patient ID: ");
        MedicalRecord record = HOSPITAL.getMedicalRecord(patientId);
        System.out.println("\nBill for " + record.getPatient().getName() + " (" + patientId + ")");
        if (record.getServices().isEmpty()) System.out.println("No services recorded yet.");
        for (MedicalService service : record.getServices()) System.out.printf("  %-30s Rs. %.2f%n", service.getServiceName(), service.getCharge());
        System.out.printf("Total: Rs. %.2f%n", record.getTotalCharges());
    }
    private static void listAppointments() {
        System.out.println("\nAppointments:");
        if (HOSPITAL.getAppointments().isEmpty()) System.out.println("  No appointments booked.");
        for (Appointment appointment : HOSPITAL.getAppointments()) System.out.println("  " + appointment);
    }
    private static String readLine(String prompt) { System.out.print(prompt); return INPUT.nextLine().trim(); }
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = INPUT.nextLine().trim();
            try { return Integer.parseInt(value); }
            catch (NumberFormatException ex) { System.out.println("Enter a whole number."); }
        }
    }
}
