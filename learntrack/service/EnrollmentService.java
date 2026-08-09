package project_learntrack.com.airtribe.learntrack.service;

import java.util.ArrayList;
import project_learntrack.com.airtribe.learntrack.entity.Enrollment;
import project_learntrack.com.airtribe.learntrack.exception.ResourceNotFoundException;
import project_learntrack.com.airtribe.learntrack.exception.ValidationException;

public class EnrollmentService {
    public ArrayList<Enrollment> enrollmentList = new ArrayList<>();

    public void enroll(Enrollment enrollment) throws ValidationException {
        if (enrollment == null) {
            throw new ValidationException("Enrollment cannot be null");
        }
        if (enrollment.getStudentId() == null || enrollment.getStudentId().trim().isEmpty()) {
            throw new ValidationException("Student ID cannot be empty");
        }
        if (enrollment.getCourseId() == null || enrollment.getCourseId().trim().isEmpty()) {
            throw new ValidationException("Course ID cannot be empty");
        }
        if (enrollment.getEnrollmentDate() == null || enrollment.getEnrollmentDate().trim().isEmpty()) {
            throw new ValidationException("Enrollment date cannot be empty");
        }
        enrollmentList.add(enrollment);
        System.out.println("Enrollment added: " + enrollment);
    }

    public ArrayList<Enrollment> getEnrollmentList(String studentId) throws ValidationException {
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new ValidationException("Student ID cannot be empty");
        }
        ArrayList<Enrollment> enrollmentListByStudentId = new ArrayList<>();
        for (Enrollment enrollment : enrollmentList) {
            if (enrollment.getStudentId().equals(studentId)) {
                enrollmentListByStudentId.add(enrollment);
            }
        }
        return enrollmentListByStudentId;
    }

    public void updateStatus(String enrollmentId, String status) throws ResourceNotFoundException, ValidationException {
        if (enrollmentId == null || enrollmentId.trim().isEmpty()) {
            throw new ValidationException("Enrollment ID cannot be empty");
        }
        Enrollment foundEnrollment = null;
        for (Enrollment enrollment : enrollmentList) {
            if (enrollment.getId().equals(enrollmentId)) {
                foundEnrollment = enrollment;
                break;
            }
        }
        if (foundEnrollment == null) {
            throw new ResourceNotFoundException("Enrollment with ID " + enrollmentId + " not found");
        }
        foundEnrollment.setStatus(status);
        System.out.println("Enrollment status updated: " + foundEnrollment);
    }
}
