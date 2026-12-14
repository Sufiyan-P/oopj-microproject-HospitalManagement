import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Composition: a patient's record owns a list of services received. */
public class MedicalRecord {
    private final Patient patient;
    private final List<MedicalService> services = new ArrayList<MedicalService>();
    public MedicalRecord(Patient patient) {
        if (patient == null) throw new IllegalArgumentException("Patient is required.");
        this.patient = patient;
    }
    public Patient getPatient() { return patient; }
    public void addService(MedicalService service) throws HospitalException {
        if (service == null) throw new HospitalException("Cannot add an empty service.");
        services.add(service);
    }
    public List<MedicalService> getServices() { return Collections.unmodifiableList(services); }
    public double getTotalCharges() { double total = 0; for (MedicalService service : services) total += service.getCharge(); return total; }
}
