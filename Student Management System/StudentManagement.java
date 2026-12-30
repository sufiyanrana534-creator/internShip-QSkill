
import java.util.ArrayList;

// Student Management class handles all CRUD operations.
public class StudentManagement {

    // ArrayList stores multiple Student objects dynamically.
    private ArrayList<Student> students = new ArrayList<>();

    // Add a new student.
    public boolean addStudent(Student student) {

        // Check whether the student ID already exists.
        if (searchStudent(student.getStudentId()) != null) {
            System.out.println("Student ID already exists!");
            return false;
        }

        students.add(student);

        System.out.println("Student added successfully!");
        return true;
    }

    // Display all student records.
    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found!");
            return;
        }

        System.out.println("\n===== STUDENT RECORDS =====");

        for (Student student : students) {
            student.displayStudent();
        }
    }

    // Search student using Student ID.
    public Student searchStudent(int id) {

        for (Student student : students) {

            if (student.getStudentId() == id) {
                return student;
            }
        }

        return null;
    }

    // Update an existing student's details.
    public boolean updateStudent(int id, String name,
                                 int age, String course,
                                 double marks) {

        Student student = searchStudent(id);

        if (student == null) {
            System.out.println("Student not found!");
            return false;
        }

        // Update details using setter methods.
        student.setName(name);
        student.setAge(age);
        student.setCourse(course);
        student.setMarks(marks);

        System.out.println("Student updated successfully!");
        return true;
    }

    // Delete student using Student ID.
    public boolean deleteStudent(int id) {

        Student student = searchStudent(id);

        if (student == null) {
            System.out.println("Student not found!");
            return false;
        }

        students.remove(student);

        System.out.println("Student deleted successfully!");
        return true;
    }
}
