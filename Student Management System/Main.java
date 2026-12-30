
import java.util.Scanner;

// Main class: Program execution starts from here.
public class Main {

    // Scanner for taking user input.
    private static Scanner sc = new Scanner(System.in);

    // Object of StudentManagement class.
    private static StudentManagement manager =
            new StudentManagement();

    // Method to read and validate integer input.
    public static int readInt(String message) {

        while (true) {
            try {
                System.out.print(message);
                int value = Integer.parseInt(sc.nextLine());

                return value;

            } catch (NumberFormatException e) {
                System.out.println(
                    "Invalid input! Please enter a valid integer."
                );
            }
        }
    }

    // Method to read and validate decimal input.
    public static double readDouble(String message) {

        while (true) {
            try {
                System.out.print(message);
                double value = Double.parseDouble(sc.nextLine());

                if (!Double.isFinite(value)) {
                    throw new NumberFormatException();
                }

                return value;

            } catch (NumberFormatException e) {
                System.out.println(
                    "Invalid input! Please enter a valid number."
                );
            }
        }
    }

    // Method to read non-empty text.
    public static String readString(String message) {

        while (true) {
            System.out.print(message);
            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Input cannot be empty!");
        }
    }

    // Add student operation.
    public static void addStudent() {

        try {
            int id = readInt("Enter Student ID: ");
            String name = readString("Enter Student Name: ");
            int age = readInt("Enter Student Age: ");
            String course = readString("Enter Course: ");
            double marks = readDouble("Enter Marks (0-100): ");

            // Create a new Student object.
            Student student = new Student(
                id, name, age, course, marks
            );

            // Add student to the ArrayList.
            manager.addStudent(student);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Update student operation.
    public static void updateStudent() {

        int id = readInt("Enter Student ID to update: ");

        // Check whether student exists before asking for details.
        if (manager.searchStudent(id) == null) {
            System.out.println("Student not found!");
            return;
        }

        try {
            String name = readString("Enter New Name: ");
            int age = readInt("Enter New Age: ");
            String course = readString("Enter New Course: ");
            double marks = readDouble("Enter New Marks (0-100): ");

            manager.updateStudent(id, name, age, course, marks);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Search student operation.
    public static void searchStudent() {

        int id = readInt("Enter Student ID to search: ");

        Student student = manager.searchStudent(id);

        if (student != null) {
            System.out.println("Student Found!");
            student.displayStudent();
        } else {
            System.out.println("Student not found!");
        }
    }

    // Delete student operation.
    public static void deleteStudent() {

        int id = readInt("Enter Student ID to delete: ");

        manager.deleteStudent(id);
    }

    // Main method: Entry point of the application.
    public static void main(String[] args) {

        int choice;

        // Menu-driven interface.
        do {
            System.out.println("\n-------------------------------");
            System.out.println("   STUDENT MANAGEMENT SYSTEM");
            System.out.println("-------------------------------");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.println("------------------------");

            choice = readInt("Enter your choice: ");

            // Execute operation according to user choice.
            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    manager.displayStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println(
                        "Thank you for using Student Management System!"
                    );
                    break;

                default:
                    System.out.println(
                        "Invalid choice! Please select 1 to 6."
                    );
            }

        } while (choice != 6);

        // Close Scanner after program execution.
        sc.close();
    }
}
