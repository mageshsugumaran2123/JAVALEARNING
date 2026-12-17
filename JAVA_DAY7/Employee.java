class Employee {

    int employeeId;
    String name;
    double salary;

    static int nextId = 1001;
    static int count = 0;

    Employee(String name, double salary) {

        this.name = name;
        this.salary = salary;

        employeeId = nextId++;

        count++;
    }

    void display() {

        System.out.println(
            employeeId + " " +
            name + " " +
            salary
        );
    }

    static void displayCount() {

        System.out.println("Total Employees: " + count);
    }

    public static void main(String[] args) {

        Employee e1 = new Employee("Magesh", 50000);
        Employee e2 = new Employee("Arun", 40000);
        Employee e3 = new Employee("Rahul", 35000);
        Employee e4 = new Employee("Priya", 45000);
        Employee e5 = new Employee("Kumar", 30000);

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        Employee.displayCount();
    }
}