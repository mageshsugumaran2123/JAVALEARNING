
import java.util.Scanner;

class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int rollNumber;
    String department;

    Student(String name, int age, int rollNumber, String department) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.department = department;
    }

    void display() {
        super.display();
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Department: " + department);
    }
}

class GraduateStudent extends Student {
    double cgpa;
    String thesisTitle;

    GraduateStudent(String name, int age, int rollNumber,
                    String department, double cgpa, String thesisTitle) {

        super(name, age, rollNumber, department);
        this.cgpa = cgpa;
        this.thesisTitle = thesisTitle;
    }

    void display() {
        super.display();

        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis Title: " + thesisTitle);

        if (cgpa >= 8.5) {
            System.out.println("Result: Distinction");
        } 
        else if (cgpa >= 7) {
            System.out.println("Result: First Class");
        } 
        else {
            System.out.println("Result: Pass");
        }
    }
}

public class StudentResult {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Roll Number: ");
        int rollNumber = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter CGPA: ");
        double cgpa = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter Thesis Title: ");
        String thesisTitle = sc.nextLine();

        GraduateStudent gs = new GraduateStudent(
            name, age, rollNumber, department, cgpa, thesisTitle
        );

        System.out.println("\n--- Student Result ---");
        gs.display();

        sc.close();
    }
}
