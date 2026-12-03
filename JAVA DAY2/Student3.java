
class Student {

    // Three data members
    private int rollNo = 101;
    String name = "Magesh";       // Default
    public String department = "IT";

    // Three methods

    // Private method
    private void displayRollNo() {
        System.out.println("Roll Number: " + rollNo);
    }

    // Default method
    void displayName() {
        System.out.println("Name: " + name);
    }

    // Public method
    public void displayDepartment() {
        System.out.println("Department: " + department);
    }

    // Public method to access private members
    public void showRollNo() {
        displayRollNo();
    }
}

public class Main {

    public static void main(String[] args) {

        Student s = new Student();

        s.showRollNo();
        s.displayName();
        s.displayDepartment();

    }
}
            