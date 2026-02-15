package services;

import model.Course;
import model.Student;

import java.util.HashMap;
import java.util.Map;

public class RegistrationService {

    private Map<String, Student> students = new HashMap<>();
    private Map<String, Course> courses = new HashMap<>();

    public void addStudent(Student student) {
        students.put(student.getStudentId(), student);
    }

    public void addCourse(Course course) {
        courses.put(course.getCourseCode(), course);
    }

    public void registerStudent(String studentId, String courseCode) {

        Student student = students.get(studentId);
        Course course = courses.get(courseCode);

        if (student == null || course == null) {
            System.out.println("Invalid Student ID or Course Code.");
            return;
        }

        if (course.isFull()) {
            System.out.println("Course is full!");
            return;
        }

        if (student.getRegisteredCourses().contains(course)) {
            System.out.println("Student already registered for this course.");
            return;
        }

        student.registerCourse(course);
        course.incrementEnrollment();

        System.out.println("Registration successful!");
    }

    public void dropCourse(String studentId, String courseCode) {

        Student student = students.get(studentId);
        Course course = courses.get(courseCode);

        if (student == null || course == null) {
            System.out.println("Invalid Student ID or Course Code.");
            return;
        }

        if (!student.getRegisteredCourses().contains(course)) {
            System.out.println("Student is not registered in this course.");
            return;
        }

        student.dropCourse(course);
        course.decrementEnrollment();

        System.out.println("Course dropped successfully!");
    }

    public void viewStudentCourses(String studentId) {

        Student student = students.get(studentId);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Courses for " + student.getName() + ":");

        for (Course course : student.getRegisteredCourses()) {
            System.out.println(course.getCourseCode() + " - " + course.getCourseName());
        }
    }
}
