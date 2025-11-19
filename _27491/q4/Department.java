package _27491.q4;

public class Department extends Organization{
    private String deptName;
    private String deptCode;

    public Department(int id, String createdDate, String updatedDate,
                      String orgName, String address, String contactEmail,
                      String deptName, String deptCode) {

        super(id, createdDate, updatedDate, orgName, address, contactEmail);

        if (deptName == null || deptName.isEmpty()) {
            throw new IllegalArgumentException("Department name cannot be empty.");
        }
        if (!isValidDeptCode(deptCode)) {
            throw new IllegalArgumentException("Department code must be alphanumeric and at least 3 characters.");
        }

        this.deptName = deptName;
        this.deptCode = deptCode;
    }

    private boolean isValidDeptCode(String code) {
        if (code == null || code.length() < 3) return false;

        for (int i = 0; i < code.length(); i++) {
            char c = code.charAt(i);
            if (!(c >= 'A' && c <= 'Z') &&
                    !(c >= 'a' && c <= 'z') &&
                    !(c >= '0' && c <= '9')) return false;
        }
        return true;
    }

    public String getDeptName() { return deptName; }
    public String getDeptCode() { return deptCode; }

    @Override
    public String toString() {
        return super.toString() +
                ", Department: " + deptName +
                ", DeptCode: " + deptCode;
    }
}
