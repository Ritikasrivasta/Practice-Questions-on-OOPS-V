// Class demonstrating encapsulation
class Student {
    // Private instance variables (data hidden)
    private String name;
    private int age;
    private double gpa;

    // Constructor to initialize variables
    public Student(String name, int age, double gpa) {
        this.name = name;
        this.age = age;
        this.gpa = gpa;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for age
    public int getAge() {
        return age;
    }

    // Setter for age
    public void setAge(int age) {
        if (age > 0) {  // simple validation
            this.age = age;
        } else {
            System.out.println("Age must be positive!");
        }
    }

    // Getter for GPA
    public double getGpa() {
        return gpa;
    }

    // Setter for GPA
    public void setGpa(double gpa) {
        if (gpa >= 0 && gpa <= 4.0) { // GPA validation
            this.gpa = gpa;
        } else {
            System.out.println("GPA must be between 0 and 4.0");
        }
    }

    // Display method
    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age + ", GPA: " + gpa);
    }
}

// Main class
public class EncapsulationDemo {
    public static void main(String[] args) {

        // Create a Student object
        Student s = new Student("Alice", 20, 3.8);

        // Access private data using getters
        System.out.println("Initial Details:");
        s.displayInfo();

        // Modify data using setters
        s.setName("Alice Johnson");
        s.setAge(21);
        s.setGpa(3.9);

        // Display updated info
        System.out.println("Updated Details:");
        s.displayInfo();
    }
}
