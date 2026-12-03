
class Student {

    int rollNo;
    String name;
    String course;
    double fees;
    String email;

    // Constructor 1
    Student(int rollNo, String name) {
        this(rollNo, name, "General", 50000.0, null);
    }

    // Constructor 2
    Student(int rollNo, String name, String course) {
        this(rollNo, name, course, 50000.0, null);
    }

    // Constructor 3
    Student(int rollNo, String name, String course, double fees) {
        this(rollNo, name, course, fees, null);
    }

    // Constructor 4
    Student(int rollNo, String name, String course,
            double fees, String email) {

        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.fees = fees;

        this.email = email == null
                ? rollNo + "@student.com"
                : email;
    }

    // Copy constructor
    Student(Student s) {

        this(s.rollNo, s.name, s.course, s.fees, s.email);
    }

    void display() {

        System.out.println("\nRoll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Fees: " + fees);
        System.out.println("Email: " + email);
    }

    public static void main(String[] args) {

        Student s1 = new Student(101, "Gokul");

        Student s2 = new Student(102, "Arun", "Java");

        Student s3 = new Student(103, "Kumar", "Python", 60000);

        Student s4 = new Student(104, "Ravi",
                "IT", 70000, "ravi@gmail.com");

        Student s5 = new Student(s4);

        s1.display();
        s2.display();
        s3.display();
        s4.display();
        s5.display();

        // Change original
        s4.name = "Changed Name";

        System.out.println("\nAfter changing original:");
        s4.display();

        System.out.println("\nCopied student:");
        s5.display();
    }
}