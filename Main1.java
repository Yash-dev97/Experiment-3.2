import java.util.*;

class Main1 {
    private int id;
    private String name;
    private String course;
    private int marks;

    public Student(int id, String name, String course, int marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    // Getters & Setters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public int getMarks() { return marks; }

    public void setName(String name) { this.name = name; }
    public void setCourse(String course) { this.course = course; }
    public void setMarks(int marks) { this.marks = marks; }

    public void display() {
        System.out.println(id + "\t" + name + "\t" + course + "\t" + marks);
    }
}

public class Main1 {
    private static Map<Integer, Student> database = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Student CRUD Portal (Simulated Hibernate) ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> updateStudent();
                case 4 -> deleteStudent();
                case 5 -> {
                    System.out.println("Exiting program...");
                    return;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        Student s = new Student(id, name, course, marks);
        database.put(id, s);
        System.out.println("✅ Student added successfully!");
    }

    private static void viewStudents() {
        if (database.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\nID\tName\tCourse\tMarks");
        System.out.println("------------------------------------");
        for (Student s : database.values()) {
            s.display();
        }
    }

    private static void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        Student s = database.get(id);
        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.print("Enter new Name: ");
        String name = sc.nextLine();
        System.out.print("Enter new Course: ");
        String course = sc.nextLine();
        System.out.print("Enter new Marks: ");
        int marks = sc.nextInt();

        s.setName(name);
        s.setCourse(course);
        s.setMarks(marks);
        System.out.println("✅ Student updated successfully!");
    }

    private static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();

        if (database.remove(id) != null)
            System.out.println("🗑️ Student deleted successfully!");
        else
            System.out.println("Student not found!");
    }
}
