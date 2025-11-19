package _27491.q5;

public class Course extends Department{
    private String courseName;
    private String courseCode;
    private int credits;

    public Course(int id, String createdDate, String updatedDate,
                  String institutionName, String code, String address,
                  String departmentName, String departmentHead,
                  String courseName, String courseCode, int credits) {

        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead);

        if (courseName == null || courseName.isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty.");
        }
        if (courseCode == null || courseCode.isEmpty()) {
            throw new IllegalArgumentException("Course code cannot be empty.");
        }
        if (!isValidCredits(credits)) {
            throw new IllegalArgumentException("Credits must be > 0.");
        }

        this.courseName = courseName;
        this.courseCode = courseCode;
        this.credits = credits;
    }

    private boolean isValidCredits(int credits) {
        return credits > 0;
    }

    public String getCourseName() { return courseName; }
    public String getCourseCode() { return courseCode; }
    public int getCredits() { return credits; }

    @Override
    public String toString() {
        return super.toString() +
                ", Course: " + courseName +
                ", CourseCode: " + courseCode +
                ", Credits: " + credits;
    }
}
