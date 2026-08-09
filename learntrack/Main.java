package project_learntrack.com.airtribe.learntrack;

import static project_learntrack.com.airtribe.learntrack.util.CommonUtil.INVALID_OPTION;

import java.util.Scanner;
import java.util.InputMismatchException;
import project_learntrack.com.airtribe.learntrack.entity.Course;
import project_learntrack.com.airtribe.learntrack.entity.Enrollment;
import project_learntrack.com.airtribe.learntrack.entity.Student;
import project_learntrack.com.airtribe.learntrack.service.CourseService;
import project_learntrack.com.airtribe.learntrack.service.EnrollmentService;
import project_learntrack.com.airtribe.learntrack.service.StudentService;
import project_learntrack.com.airtribe.learntrack.exception.ResourceNotFoundException;
import project_learntrack.com.airtribe.learntrack.exception.ValidationException;

public class Main {
    private static StudentService studentService = new StudentService();
    private static CourseService courseService = new CourseService();
    private static EnrollmentService enrollmentService = new EnrollmentService();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean run = true;
        while (run) {
            try {
                System.out.println("\n=== Main Menu ===");
                System.out.println("Enter option: 1.Student Mgmt 2.Course Mgmt 3.Enrollment Mgmt 4.Exit");
                int mainOption = sc.nextInt();
                sc.nextLine();

                switch (mainOption) {
                    case 1:
                        handleStudentManagement(sc);
                        break;
                    case 2:
                        handleCourseManagement(sc);
                        break;
                    case 3:
                        handleEnrollmentManagement(sc);
                        break;
                    case 4:
                        run = false;
                        System.out.println("Exiting application...");
                        break;
                    default:
                        System.out.println(INVALID_OPTION + " Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Invalid input. Please enter a valid number.");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }
        sc.close();
    }

    private static void handleStudentManagement(Scanner sc) {
        System.out.println("\n=== Student Management ===");
        System.out.println("Select option: 1.Add new student 2.View all students 3.Search student by ID 4.Deactivate a student 5.Back to Main Menu");
        try {
            int studentOption = sc.nextInt();
            sc.nextLine();

            switch (studentOption) {
                case 1:
                    System.out.print("Enter first name: ");
                    String firstName = sc.nextLine().trim();
                    System.out.print("Enter last name: ");
                    String lastName = sc.nextLine().trim();
                    System.out.print("Enter email: ");
                    String email = sc.nextLine().trim();
                    System.out.print("Enter batch: ");
                    String batch = sc.nextLine().trim();

                    try {
                        Student student;
                        if (email.isEmpty()) {
                            student = new Student(firstName, lastName, batch, true);
                        } else {
                            student = new Student(firstName, lastName, email, batch, true);
                        }
                        studentService.addStudent(student);
                    } catch (ValidationException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 2:
                    System.out.println("\n--- All Students ---");
                    System.out.printf("%-5s | %-15s | %-15s | %-25s | %-10s | %-8s%n", "ID", "First Name", "Last Name", "Email", "Batch", "Status");
                    System.out.println("------+--------+---------+---------+-------+-------");
                    for (Student i : studentService.getstudentList()) {
                        System.out.printf("%-5s | %-15s | %-15s | %-25s | %-10s | %-8s%n",
                            i.getId(),
                            i.getFirstName(),
                            i.getLastName(),
                            i.getEmail(),
                            i.getBatch(),
                            i.isActive() ? "Active" : "Inactive");
                    }
                    break;
                case 3:
                    System.out.print("Enter student ID: ");
                    String studentId = sc.nextLine().trim();
                    try {
                        Student foundStudent = studentService.getStudent(studentId);
                        System.out.println("Student found: " + foundStudent.getFirstName() + " " + foundStudent.getLastName() + " " + foundStudent.getEmail() + " " + foundStudent.getBatch() + " " + foundStudent.isActive());
                    } catch (ResourceNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 4:
                    System.out.print("Enter student ID to deactivate: ");
                    String deactivateId = sc.nextLine().trim();
                    try {
                        studentService.toggleStudent(deactivateId);
                    } catch (ResourceNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 5:
                    break;
                default:
                    System.out.println(INVALID_OPTION);
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input. Please enter a valid number.");
            sc.nextLine();
        }
    }

    private static void handleCourseManagement(Scanner sc) {
        System.out.println("\n=== Course Management ===");
        System.out.println("Select option: 1.Add new course 2.View all courses 3.Activate/Deactivate a course 4.Back to Main Menu");
        try {
            int courseOption = sc.nextInt();
            sc.nextLine();

            switch (courseOption) {
                case 1:
                    System.out.print("Enter course name: ");
                    String courseName = sc.nextLine().trim();
                    System.out.print("Enter description: ");
                    String description = sc.nextLine().trim();
                    System.out.print("Enter duration in weeks: ");
                    String duration = sc.nextLine().trim();
                    try {
                        Course course = new Course(courseName, description, duration, true);
                        courseService.addCourse(course);
                    } catch (ValidationException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 2:
                    System.out.println("\n--- All Courses ---");
                    System.out.printf("%-5s | %-20s | %-30s | %-10s | %-8s%n", "ID", "Course Name", "Description", "Duration", "Status");
                    System.out.println("------+----------------------+---------------------+---------+-------");
                    for (Course c : courseService.getCourseList()) {
                        System.out.printf("%-5s | %-20s | %-30s | %-10s | %-8s%n",
                            c.getId(),
                            c.getCourseName(),
                            c.getDescription(),
                            c.getDurationInWeeks(),
                            c.isActive() ? "Active" : "Inactive");
                    }
                    break;
                case 3:
                    System.out.print("Enter course ID to toggle status: ");
                    String courseId = sc.nextLine().trim();
                    try {
                        courseService.toggleCourse(courseId);
                    } catch (ResourceNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 4:
                    break;
                default:
                    System.out.println(INVALID_OPTION);
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input. Please enter a valid number.");
            sc.nextLine();
        }
    }

    private static void handleEnrollmentManagement(Scanner sc) {
        System.out.println("\n=== Enrollment Management ===");
        System.out.println("Select option: 1.Enroll a student in a course 2.View enrollments for a student 3.Mark enrollment as completed/cancelled 4.Back to Main Menu");
        try {
            int enrollmentOption = sc.nextInt();
            sc.nextLine();

            switch (enrollmentOption) {
                case 1:
                    System.out.print("Enter student ID: ");
                    String studentId = sc.nextLine().trim();
                    System.out.print("Enter course ID: ");
                    String courseId = sc.nextLine().trim();
                    System.out.print("Enter enrollment date (yyyy-MM-dd): ");
                    String enrollmentDate = sc.nextLine().trim();
                    System.out.print("Enter status (ACTIVE/INACTIVE/COMPLETED): ");
                    String status = sc.nextLine().trim().toUpperCase();
                    try {
                        Enrollment enrollment = new Enrollment(studentId, courseId, enrollmentDate, status);
                        enrollmentService.enroll(enrollment);
                    } catch (ValidationException | IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 2:
                    System.out.print("Enter student ID: ");
                    String viewStudentId = sc.nextLine().trim();
                    try {
                        System.out.println("\n--- Enrollments for Student ---");
                        System.out.printf("%-5s | %-10s | %-10s | %-15s | %-12s%n", "ID", "Student ID", "Course ID", "Enroll Date", "Status");
                        System.out.println("------+----------+----------+----------+-----------");
                        for (Enrollment e : enrollmentService.getEnrollmentList(viewStudentId)) {
                            System.out.printf("%-5s | %-10s | %-10s | %-15s | %-12s%n",
                                e.getId(),
                                e.getStudentId(),
                                e.getCourseId(),
                                e.getEnrollmentDate(),
                                e.getStatus());
                        }
                    } catch (ValidationException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 3:
                    System.out.print("Enter enrollment ID: ");
                    String enrollmentId = sc.nextLine().trim();
                    System.out.print("Enter new status (ACTIVE/INACTIVE/COMPLETED): ");
                    String newStatus = sc.nextLine().trim().toUpperCase();
                    try {
                        enrollmentService.updateStatus(enrollmentId, newStatus);
                    } catch (ResourceNotFoundException | ValidationException | IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 4:
                    break;
                default:
                    System.out.println(INVALID_OPTION);
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input. Please enter a valid number.");
            sc.nextLine();
        }
    }
}
