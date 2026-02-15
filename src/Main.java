// class main {
//     public static void main(String[] args) {
//         System.out.println("Hello, World!");
//     }
    
// }
import model.Course;
import model.Student;
import services.RegistrationService;

import java.util.Scanner;

public class Main {                 

    public static void main(String[] args) {

        RegistrationService service = new RegistrationService();
        Scanner scanner = new Scanner(System.in);

        // Sample Data
        service.addStudent(new Student("S001", "Sammy"));
        service.addStudent(new Student("S002", "John"));

        service.addCourse(new Course("CSC101", "Introduction to Programming", 2));
        service.addCourse(new Course("MTH101", "Calculus I", 3));

        while (true) {
            System.out.println("\n=== COURSE REGISTRATION SYSTEM ===");
            System.out.println("1. Register Course");
            System.out.println("2. Drop Course");
            System.out.println("3. View Student Courses");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    String studentId = scanner.next();
                    System.out.print("Enter Course Code: ");
                    String courseCode = scanner.next();
                    service.registerStudent(studentId, courseCode);
                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    studentId = scanner.next();
                    System.out.print("Enter Course Code: ");
                    courseCode = scanner.next();
                    service.dropCourse(studentId, courseCode);
                    break;

                case 3:
                    System.out.print(   "Enter Student ID: ");
                    studentId = scanner.next();
                    service.viewStudentCourses(studentId);
                    break;

                case 4:
                    System.out.println("Exiting...");
                    scanner.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
