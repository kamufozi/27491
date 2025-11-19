package _27491.q5;

public class AttendanceSummary extends LeaveRequest {
    private String reportDate;
    private int totalPresent;
    private int totalAbsent;

    public AttendanceSummary(int id, String createdDate, String updatedDate,
                             String institutionName, String code, String address,
                             String departmentName, String departmentHead,
                             String courseName, String courseCode, int credits,
                             String instructorName, String email, String phone,
                             String studentName, String studentID, int age,
                             String sessionDate, String topic,
                             String sessionID, String status,
                             String requestDate, String reason, boolean approved,
                             String reportDate, int totalPresent, int totalAbsent) {
        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead, courseName, courseCode, credits, instructorName, email, phone, studentName, studentID, age, sessionDate, topic, sessionID, status, requestDate, reason, approved);
        if (reportDate == null || reportDate.isEmpty()) {
            throw new IllegalArgumentException("Report date cannot be empty.");
        }
        if (!isNonNegative(totalPresent)) {
            throw new IllegalArgumentException("Total present must be >= 0.");
        }
        if (!isNonNegative(totalAbsent)) {
            throw new IllegalArgumentException("Total absent must be >= 0.");
        }
        this.reportDate = reportDate;
        this.totalPresent = totalPresent;
        this.totalAbsent = totalAbsent;
    }

    private boolean isNonNegative(int value) {
        return value >= 0;
    }

    public String getReportDate() { return reportDate; }
    public int getTotalPresent() { return totalPresent; }
    public int getTotalAbsent() { return totalAbsent; }

    public void generateSummary() {
        int totalSessions = totalPresent + totalAbsent;
        double attendancePercentage = 0.0;
        if (totalSessions > 0) {
            attendancePercentage = (double) totalPresent / totalSessions * 100;
        }

        System.out.println("27491:========== ATTENDANCE SUMMARY ==========");
        System.out.println("27491:Total Present: " + totalPresent);
        System.out.println("27491:Total Absent: " + totalAbsent);
        System.out.println("27491:Total Sessions: " + totalSessions);
        System.out.println("27491:Attendance Percentage: " + String.format("%.2f", attendancePercentage) + "%");
        System.out.println("27491:Report Date: " + reportDate);
        System.out.println("27491:Student: " + getStudentName());
        System.out.println("27491:Student ID: " + getStudentID());
        System.out.println("27491:Course: " + getCourseName());
        System.out.println("27491:========================================");
    }

    @Override
    public String toString() {
        return super.toString() + ", ReportDate: " + reportDate + ", TotalPresent: " + totalPresent + ", TotalAbsent: " + totalAbsent;
    }
}
