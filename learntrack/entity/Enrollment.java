package project_learntrack.com.airtribe.learntrack.entity;

import static project_learntrack.com.airtribe.learntrack.util.CommonUtil.enrollmentStatus;
import static project_learntrack.com.airtribe.learntrack.util.CommonUtil.getNextID;

import java.util.Arrays;

public class Enrollment {
    // id, studentId, courseId, enrollmentDate, status
    private String id;
    private String studentId;
    private String courseId;
    private String enrollmentDate;
    private String status;

    public Enrollment(String studentId, String courseId, String enrollmentDate, String status) {
        this.id = getNextID();
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = enrollmentDate;
        if (Arrays.stream(enrollmentStatus).anyMatch(s -> s.equalsIgnoreCase(status))) {
            this.status = status.toUpperCase();
        }
        else {
            throw new IllegalArgumentException("Invalid status for enrollment");
        }
    }

    public String getId() {
        return id;
    }
    public String getStudentId() {
        return studentId;
    }
    public String getCourseId() {
        return courseId;
    }
    public String getEnrollmentDate() {
        return enrollmentDate;
    }
    public String getStatus() {
        return status;
    }
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }
    public void setEnrollmentDate(String enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }
    public void setStatus(String status) {
        if (Arrays.stream(enrollmentStatus).anyMatch(s -> s.equalsIgnoreCase(status))) {
            this.status = status.toUpperCase();
        }
        else {
            throw new IllegalArgumentException("Invalid status for enrollment");
        }
    }
}