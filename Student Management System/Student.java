
// Student class inherits Person class.
// Inheritance ki help se name aur age properties reuse hongi.

public class Student extends Person {

    // Student ki unique ID aur academic details.
    private int studentId;
    private String course;
    private double marks;

    // Constructor: Student ki saari details initialize karta hai.
    public Student(int studentId, String name, int age,
                   String course, double marks) {

        // Parent class constructor call.
        super(name, age);

        setStudentId(studentId);
        setCourse(course);
        setMarks(marks);
    }

    // Getter and setter for Student ID.
    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        if (studentId <= 0) {
            throw new IllegalArgumentException(
                "Student ID must be positive!"
            );
        }
        this.studentId = studentId;
    }

    // Getter and setter for Course.
    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        if (course == null || course.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Course cannot be empty!"
            );
        }
        this.course = course.trim();
    }

    // Getter and setter for Marks.
    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException(
                "Marks must be between 0 and 100!"
            );
        }
        this.marks = marks;
    }

    // Student details display karne ke liye method.
    public void displayStudent() {
        System.out.println("--------------------------------");
        System.out.println("Student ID : " + studentId);
        System.out.println("Name       : " + getName());
        System.out.println("Age        : " + getAge());
        System.out.println("Course     : " + course);
        System.out.println("Marks      : " + marks);
        System.out.println("--------------------------------");
    }
}
