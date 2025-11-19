package _27491.q5;

public class AttendanceRecord extends ClassSession{
    private String sessionID;
    private String status;

    public AttendanceRecord(int id, String createdDate, String updatedDate,
                            String institutionName, String code, String address,
                            String departmentName, String departmentHead,
                            String courseName, String courseCode, int credits,
                            String instructorName, String email, String phone,
                            String studentName, String studentID, int age,
                            String sessionDate, String topic,
                            String sessionID, String status) {

        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead,
                courseName, courseCode, credits, instructorName, email, phone, studentName, studentID, age,
                sessionDate, topic);

        if (sessionID == null || sessionID.isEmpty()) {
            throw new IllegalArgumentException("Session ID cannot be empty.");
        }
        if (!isValidStatus(status)) {
            throw new IllegalArgumentException("Status must be 'Present' or 'Absent'.");
        }

        this.sessionID = sessionID;
        this.status = status;
    }

    private boolean isValidStatus(String status) {
        return status != null && (status.equals("Present") || status.equals("Absent"));
    }

    public String getSessionID() { return sessionID; }
    public String getStatus() { return status; }

    @Override
    public String toString() {
        return super.toString() +
                ", SessionID: " + sessionID +
                ", Status: " + status;
    }
}
