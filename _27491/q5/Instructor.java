package _27491.q5;

public class Instructor extends Course{
    private String instructorName;
    private String email;
    private String phone;

    public Instructor(int id, String createdDate, String updatedDate,
                      String institutionName, String code, String address,
                      String departmentName, String departmentHead,
                      String courseName, String courseCode, int credits,
                      String instructorName, String email, String phone) {

        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead,
                courseName, courseCode, credits);

        if (instructorName == null || instructorName.isEmpty()) {
            throw new IllegalArgumentException("Instructor name cannot be empty.");
        }
        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email format.");
        }
        if (!isValidPhone(phone)) {
            throw new IllegalArgumentException("Phone must be exactly 10 digits.");
        }

        this.instructorName = instructorName;
        this.email = email;
        this.phone = phone;
    }

    private boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) return false;
        if (!email.contains("@")) return false;
        if (email.startsWith("@") || email.endsWith("@")) return false;
        return true;
    }

    private boolean isValidPhone(String phone) {
        if (phone == null || phone.length() != 10) return false;
        for (int i = 0; i < phone.length(); i++) {
            if (phone.charAt(i) < '0' || phone.charAt(i) > '9') return false;
        }
        return true;
    }

    public String getInstructorName() { return instructorName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }

    @Override
    public String toString() {
        return super.toString() +
                ", Instructor: " + instructorName +
                ", Email: " + email +
                ", Phone: " + phone;
    }
}
