/** Shared base class for billable hospital services. */
public abstract class HospitalService implements MedicalService {
    private final String serviceCode;
    private final String serviceName;
    private final double baseCharge;

    protected HospitalService(String serviceCode, String serviceName, double baseCharge) {
        if (serviceCode == null || serviceCode.trim().isEmpty()) throw new IllegalArgumentException("Service code is required.");
        if (serviceName == null || serviceName.trim().isEmpty()) throw new IllegalArgumentException("Service name is required.");
        if (baseCharge < 0) throw new IllegalArgumentException("Charge cannot be negative.");
        this.serviceCode = serviceCode;
        this.serviceName = serviceName;
        this.baseCharge = baseCharge;
    }

    public String getServiceCode() { return serviceCode; }
    @Override public String getServiceName() { return serviceName; }
    public double getBaseCharge() { return baseCharge; }
    @Override public abstract double getCharge();
    public abstract String getServiceType();
}
