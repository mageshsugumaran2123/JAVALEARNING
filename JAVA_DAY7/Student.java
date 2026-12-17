class Student {

    int studentId;
    String name;

    static int count = 0;

    Student(int studentId, String name) {

        this.studentId = studentId;
        this.name = name;

        count++;
    }

    void display() {

        System.out.println(
            "ID: " + studentId +
            " Name: " + name
        );
    }

    static int getCount() {

        return count;
    }

    public static void main(String[] args) {

        Student s1 = new Student(101, "Magesh");
        Student s2 = new Student(102, "Arun");
        Student s3 = new Student(103, "Rahul");
        Student s4 = new Student(104, "Priya");

        s1.display();
        s2.display();
        s3.display();
        s4.display();

        System.out.println(
            "Total Students: " + Student.getCount()
        );
    }
}