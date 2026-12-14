import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Hospital composes patients, appointments, and medical records. */
public class Hospital {
    private final String name;
    private final Map<String, Patient> patients = new LinkedHashMap<String, Patient>();
    private final List<Appointment> appointments = new ArrayList<Appointment>();
    private final Map<String, MedicalRecord> records = new LinkedHashMap<String, MedicalRecord>();
    public Hospital(String name) { this.name = name; }
    public String getName() { return name; }
    public void registerPatient(Patient patient) throws HospitalException {
        if (patient == null) throw new HospitalException("Patient details are missing.");
        if (patients.containsKey(patient.getPatientId())) throw new HospitalException("A patient with that ID is already registered.");
        patients.put(patient.getPatientId(), patient);
        records.put(patient.getPatientId(), new MedicalRecord(patient));
    }
    public Patient findPatient(String id) throws HospitalException {
        Patient patient = patients.get(id);
        if (patient == null) throw new HospitalException("No patient found with ID " + id + ".");
        return patient;
    }
    public Appointment bookAppointment(String appointmentId, String patientId, Consultation doctor, LocalDate date, LocalTime time) throws HospitalException {
        Patient patient = findPatient(patientId);
        for (Appointment existing : appointments) {
            if (existing.getConsultation().getDoctorName().equalsIgnoreCase(doctor.getDoctorName()) && existing.getDate().equals(date) && existing.getTime().equals(time))
                throw new HospitalException("That doctor already has an appointment at this time.");
        }
        Appointment appointment = new Appointment(appointmentId, patient, doctor, date, time);
        appointments.add(appointment);
        records.get(patientId).addService(doctor);
        return appointment;
    }
    public void addLabTest(String patientId, LaboratoryTest test) throws HospitalException {
        findPatient(patientId);
        records.get(patientId).addService(test);
    }
    public List<Patient> getPatients() { return new ArrayList<Patient>(patients.values()); }
    public List<Appointment> getAppointments() { return new ArrayList<Appointment>(appointments); }
    public MedicalRecord getMedicalRecord(String patientId) throws HospitalException {
        findPatient(patientId);
        return records.get(patientId);
    }
}
