import java.util.ArrayList;

class Course {
    private String name;
    private int credits;
    private double grade;

    public Course(String name, int credits) {
        this.name = name;
        this.credits = credits;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public double getGrade() {
        return grade;
    }

    public int getCredits() {
        return credits;
    }

    public String getName() {
        return name;
    }

    public String getLetterGrade() {
        if (grade >= 4.0) return "A";
        else if (grade >= 3.5) return "B+";
        else if (grade >= 3.0) return "B";
        else if (grade >= 2.0) return "C";
        else return "F";
    }
}

class Student {
    private String name;
    private int id;
    private ArrayList<Course> courses;

    public Student(String name, int id) {
        this.name = name;
        this.id = id;
        courses = new ArrayList<>();
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }

    public ArrayList<Course> getCourses() {
        return courses;
    }

    public double getGPA() {
        if (courses.size() == 0) return 0;

        double total = 0;
        for (Course course : courses) {
            total += course.getGrade();
        }
        return total / courses.size();
    }
g
    public String getTranscript() {
        String transcript = "Name: " + name + "\nID: " + id + "\n";
        for (Course course : courses) {
            transcript += "Course: " + course.getName() +
                          " (" + course.getCredits() + " credits) " +
                          "Grade: " + course.getGrade() +
                          " (" + course.getLetterGrade() + ")\n";
        }
        return transcript;
    }
}

public class StudentDemo {
    public static void main(String[] args) {

        Student alice = new Student("Alice", 1234);
        Course cs = new Course("Computer Science", 4);
        cs.setGrade(3.7);
        alice.addCourse(cs);

        System.out.println("Alice GPA: " + alice.getGPA());

        Course math = new Course("Math", 3);
        math.setGrade(4.0);
        alice.addCourse(math);

        System.out.println("Alice Updated GPA: " + alice.getGPA());

        Student bob = new Student("Bob", 5678);
        Course csBob = new Course("Computer Science", 4);
        csBob.setGrade(3.0);
        Course mathBob = new Course("Math", 3);
        mathBob.setGrade(3.5);
        bob.addCourse(csBob);
        bob.addCourse(mathBob);

        // Print Bob's GPA
        System.out.println("Bob GPA: " + bob.getGPA());

        // Print transcripts
        System.out.println("\nAlice Transcript:");
        System.out.println(alice.getTranscript());

        System.out.println("Bob Transcript:");
        System.out.println(bob.getTranscript());
    }
}
