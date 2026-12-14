/** A doctor's consultation, charged at its stated base rate. */
public class Consultation extends HospitalService {
    private final String doctorName;
    public Consultation(String code, String doctorName, double charge) {
        super(code, "Doctor consultation", charge);
        if (doctorName == null || doctorName.trim().isEmpty()) throw new IllegalArgumentException("Doctor name is required.");
        this.doctorName = doctorName;
    }
    public String getDoctorName() { return doctorName; }
    @Override public double getCharge() { return getBaseCharge(); }
    @Override public String getServiceType() { return "Consultation"; }
}
