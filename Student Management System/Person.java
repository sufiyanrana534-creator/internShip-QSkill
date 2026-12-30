
// Parent class: Person
// Is class mein common personal details store hongi.

public class Person {

    // Encapsulation: Variables ko private rakha gaya hai.
    private String name;
    private int age;

    // Constructor: Object create hote hi details initialize hongi.
    public Person(String name, int age) {
        setName(name);
        setAge(age);
    }

    // Name return karne ke liye getter.
    public String getName() {
        return name;
    }

    // Name update karne ke liye setter.
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty!");
        }
        this.name = name.trim();
    }

    // Age return karne ke liye getter.
    public int getAge() {
        return age;
    }

    // Age update karne ke liye setter.
    public void setAge(int age) {
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be positive!");
        }
        this.age = age;
    }
}
