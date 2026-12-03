 
class Student {

    // 3 Data Members
    private int id = 101;
    String name = "Gokul";       // Default scope
    public int age = 21;

    // 3 Methods
    private void displayId() {
        System.out.println("ID: " + id);
    }

    void displayName() {         // Default scope
        System.out.println("Name: " + name);
    }

    public void displayAge() {
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {

        Student s = new Student();

        // Accessing methods
        s.displayId();
        s.displayName();
        s.displayAge();
    }
}
