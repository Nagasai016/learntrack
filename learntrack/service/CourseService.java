package project_learntrack.com.airtribe.learntrack.service;

import java.util.ArrayList;
import project_learntrack.com.airtribe.learntrack.entity.Course;
import project_learntrack.com.airtribe.learntrack.exception.ResourceNotFoundException;
import project_learntrack.com.airtribe.learntrack.exception.ValidationException;

public class CourseService {
    public ArrayList<Course> courseList = new ArrayList<>();

    public void addCourse(Course course) throws ValidationException {
        if (course == null) {
            throw new ValidationException("Course cannot be null");
        }
        if (course.getCourseName() == null || course.getCourseName().trim().isEmpty()) {
            throw new ValidationException("Course name cannot be empty");
        }
        if (course.getDescription() == null || course.getDescription().trim().isEmpty()) {
            throw new ValidationException("Course description cannot be empty");
        }
        if (course.getDurationInWeeks() == null || course.getDurationInWeeks().trim().isEmpty()) {
            throw new ValidationException("Course duration cannot be empty");
        }
        courseList.add(course);
        System.out.println("Course added: " + course);
    }

    public void toggleCourse(String courseId) throws ResourceNotFoundException {
        if (courseId == null || courseId.trim().isEmpty()) {
            throw new ResourceNotFoundException("Course ID cannot be empty");
        }
        Course c = null;
        for (Course course : courseList) {
            if (course.getId().equals(courseId)) {
                c = course;
                break;
            }
        }
        if (c == null) {
            throw new ResourceNotFoundException("Course with ID " + courseId + " not found");
        }
        courseList.remove(c);
        c.setActive(!c.isActive());
        courseList.add(c);
        System.out.println("Course status toggled: " + c);
    }

    public ArrayList<Course> getCourseList() {
        return courseList;
    }
}
