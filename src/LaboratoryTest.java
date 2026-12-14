/** A laboratory test with a small sample-processing fee. */
public class LaboratoryTest extends HospitalService {
    private final String department;
    public LaboratoryTest(String code, String name, String department, double charge) {
        super(code, name, charge);
        if (department == null || department.trim().isEmpty()) throw new IllegalArgumentException("Lab department is required.");
        this.department = department;
    }
    public String getDepartment() { return department; }
    @Override public double getCharge() { return getBaseCharge() + 50.0; }
    @Override public String getServiceType() { return "Laboratory test"; }
}
