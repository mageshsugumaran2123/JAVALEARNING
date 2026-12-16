
import java.util.Scanner;

// Parent Class
class Institution {
    String name;
    String location;

    Institution(String name, String location) {
        this.name = name;
        this.location = location;

        System.out.println("Institution Object Created");
    }

    void display() {
        System.out.println("Institution Name: " + name);
        System.out.println("Location: " + location);
    }

    void cleanup() {
        System.out.println("Institution Object Destroyed");
    }
}

// Child Class 1
class College extends Institution {
    String affiliatedUniversity;
    int numberOfDepartments;

    College(String name, String location,
            String affiliatedUniversity, int numberOfDepartments) {

        super(name, location);

        this.affiliatedUniversity = affiliatedUniversity;
        this.numberOfDepartments = numberOfDepartments;

        System.out.println("College Object Created");
    }

    void display() {
        super.display();

        System.out.println("Affiliated University: " + affiliatedUniversity);
        System.out.println("Number of Departments: " + numberOfDepartments);
    }

    void cleanup() {
        System.out.println("College Object Destroyed");
        super.cleanup();
    }
}

// Child Class 2
class Department extends College {
    String deptName;
    String hod;

    Department(String name, String location,
               String affiliatedUniversity, int numberOfDepartments,
               String deptName, String hod) {

        super(name, location, affiliatedUniversity, numberOfDepartments);

        this.deptName = deptName;
        this.hod = hod;

        System.out.println("Department Object Created");
    }

    void display() {
        super.display();

        System.out.println("Department Name: " + deptName);
        System.out.println("HOD: " + hod);
    }

    void cleanup() {
        System.out.println("Department Object Destroyed");
        super.cleanup();
    }
}

// Main Class
public class University {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Institution Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Location: ");
        String location = sc.nextLine();

        System.out.print("Enter Affiliated University: ");
        String university = sc.nextLine();

        System.out.print("Enter Number of Departments: ");
        int departments = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Department Name: ");
        String deptName = sc.nextLine();

        System.out.print("Enter HOD Name: ");
        String hod = sc.nextLine();

        Department d = new Department(
            name, location, university, departments, deptName, hod
        );

        System.out.println("\n--- Department Details ---");
        d.display();

        System.out.println("\n--- Cleanup Process ---");

        // Cleanup happens in reverse order of construction.
        d.cleanup();

        sc.close();
    }
}
