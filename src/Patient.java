/** Patient details are encapsulated; the hospital keeps the patient's visit records. */
public class Patient {
    private final String patientId;
    private final String name;
    private final int age;
    private final String contactNumber;

    public Patient(String patientId, String name, int age, String contactNumber) {
        if (patientId == null || patientId.trim().isEmpty()) throw new IllegalArgumentException("Patient ID is required.");
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Patient name is required.");
        if (age < 0 || age > 125) throw new IllegalArgumentException("Age must be between 0 and 125.");
        this.patientId = patientId; this.name = name; this.age = age;
        this.contactNumber = contactNumber == null ? "Not provided" : contactNumber;
    }
    public String getPatientId() { return patientId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getContactNumber() { return contactNumber; }
    @Override public String toString() { return patientId + " | " + name + " | age " + age + " | contact " + contactNumber; }
}
