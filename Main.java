import java.util.Scanner;

// Dependency Class
class Course {
    private String courseName;

    public Course(String courseName) {
        this.courseName = courseName;
    }

    public void showCourse() {
        System.out.println("📘 Enrolled in course: " + courseName);
    }
}

// Dependent Class
class Student {
    private Course course;

    // Constructor Injection
    public Student(Course course) {
        this.course = course;
    }

    public void displayInfo() {
        System.out.println("🎓 Student Details:");
        course.showCourse();
    }
}

// Simulating Spring Configuration manually
class AppConfig {
    public Course course() {
        return new Course("Spring Framework (Simulated without Spring Library)");
    }

    public Student student() {
        return new Student(course());
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        AppConfig config = new AppConfig();

        System.out.println("=== Dependency Injection Example ===");
        System.out.println("1. Create Student Bean");
        System.out.println("2. Exit");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            Student student = config.student();
            student.displayInfo();
        } else {
            System.out.println("Program exited.");
        }

        sc.close();
    }
}
