import java.time.LocalDate;
import java.time.LocalTime;

/** One appointment composes a patient and a consultation service. */
public class Appointment {
    private final String appointmentId;
    private final Patient patient;
    private final Consultation consultation;
    private final LocalDate date;
    private final LocalTime time;

    public Appointment(String appointmentId, Patient patient, Consultation consultation, LocalDate date, LocalTime time) {
        if (appointmentId == null || appointmentId.trim().isEmpty()) throw new IllegalArgumentException("Appointment ID is required.");
        if (patient == null || consultation == null || date == null || time == null) throw new IllegalArgumentException("Appointment details cannot be empty.");
        this.appointmentId = appointmentId; this.patient = patient; this.consultation = consultation; this.date = date; this.time = time;
    }
    public String getAppointmentId() { return appointmentId; }
    public Patient getPatient() { return patient; }
    public Consultation getConsultation() { return consultation; }
    public LocalDate getDate() { return date; }
    public LocalTime getTime() { return time; }
    @Override public String toString() { return appointmentId + " | " + date + " " + time + " | " + patient.getName() + " with Dr. " + consultation.getDoctorName(); }
}
