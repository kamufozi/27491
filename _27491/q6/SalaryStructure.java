package _27491.q6;

public class SalaryStructure extends PayrollPeriod{
    private double basicPay;
    private double transportAllowance;
    private double housingAllowance;

    public SalaryStructure(int id, String createdDate, String updatedDate,
                           String orgName, String orgCode, String rssbNumber, String contactEmail,
                           String deptName, String deptCode, String managerName,
                           String employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                           int month, int year, String startDate, String endDate,
                           double basicPay, double transportAllowance, double housingAllowance) {

        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName,
                employeeID, fullName, position, baseSalary, rssbRegistered, month, year, startDate, endDate);

        if (!isNonNegative(basicPay)) {
            throw new IllegalArgumentException("Basic pay must be >= 0.");
        }
        if (!isNonNegative(transportAllowance)) {
            throw new IllegalArgumentException("Transport allowance must be >= 0.");
        }
        if (!isNonNegative(housingAllowance)) {
            throw new IllegalArgumentException("Housing allowance must be >= 0.");
        }

        this.basicPay = basicPay;
        this.transportAllowance = transportAllowance;
        this.housingAllowance = housingAllowance;
    }

    private boolean isNonNegative(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) return false;
        return value >= 0.0;
    }

    public double getBasicPay() { return basicPay; }
    public double getTransportAllowance() { return transportAllowance; }
    public double getHousingAllowance() { return housingAllowance; }

    @Override
    public String toString() {
        return super.toString() +
                ", BasicPay: " + String.format("%.2f", basicPay) +
                ", TransportAllowance: " + String.format("%.2f", transportAllowance) +
                ", HousingAllowance: " + String.format("%.2f", housingAllowance);
    }
}
