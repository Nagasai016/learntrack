package project_learntrack.com.airtribe.learntrack.service;

import java.util.ArrayList;
import project_learntrack.com.airtribe.learntrack.entity.Student;
import project_learntrack.com.airtribe.learntrack.exception.ResourceNotFoundException;
import project_learntrack.com.airtribe.learntrack.exception.ValidationException;

public class StudentService {
    public ArrayList<Student> studentList = new ArrayList<>();

    public void addStudent(Student student) throws ValidationException {
        if (student == null) {
            throw new ValidationException("Student cannot be null");
        }
        if (student.getFirstName() == null || student.getFirstName().trim().isEmpty()) {
            throw new ValidationException("Student first name cannot be empty");
        }
        if (student.getLastName() == null || student.getLastName().trim().isEmpty()) {
            throw new ValidationException("Student last name cannot be empty");
        }
        if (student.getBatch() == null || student.getBatch().trim().isEmpty()) {
            throw new ValidationException("Student batch cannot be empty");
        }
        studentList.add(student);
        System.out.println("Student added: " + student);
    }

    public void toggleStudent(String studentId) throws ResourceNotFoundException {
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new ResourceNotFoundException("Student ID cannot be empty");
        }
        Student s = null;
        for (Student student : studentList) {
            if (studentId.equals(student.getId())) {
                s = student;
                break;
            }
        }
        if (s == null) {
            throw new ResourceNotFoundException("Student with ID " + studentId + " not found");
        }
        studentList.remove(s);
        s.setActive(!s.isActive());
        studentList.add(s);
        System.out.println("Student status toggled: " + s);
    }

    public ArrayList<Student> getstudentList() {
        return studentList;
    }

    public Student getStudent(String studentId) throws ResourceNotFoundException {
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new ResourceNotFoundException("Student ID cannot be empty");
        }
        for (Student student : studentList) {
            if (studentId.equals(student.getId())) {
                return student;
            }
        }
        throw new ResourceNotFoundException("Student with ID " + studentId + " not found");
    }
}
