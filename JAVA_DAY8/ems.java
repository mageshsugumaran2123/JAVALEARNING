class Employee {
    int id;
    String name;
    double basicSalary;

    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    protected double calculateSalary() {
        return basicSalary;
    }
}

class PermanentEmployee extends Employee {

    PermanentEmployee(int id, String name, double salary) {
        super(id, name, salary);
    }

    public double calculateSalary() {
        double hra = basicSalary * 0.20;
        double da = basicSalary * 0.10;

        return basicSalary + hra + da;
    }
}

class ContractEmployee extends Employee {
    int days;
    double dailyWage;

    ContractEmployee(int id, String name,
                     int days, double dailyWage) {

        super(id, name, 0);
        this.days = days;
        this.dailyWage = dailyWage;
    }

    protected double calculateSalary() {
        return days * dailyWage;
    }
}

class Intern extends Employee {

    Intern(int id, String name) {
        super(id, name, 0);
    }
    public double calculateSalary() {
        return 12000;
    }
}

public class ems {
    public static void main(String[] args) {

        Employee e;

        e = new PermanentEmployee(101, "Magesh", 30000);
        System.out.println(e.name + " Salary: "
                           + e.calculateSalary());

        e = new ContractEmployee(102, "Arun", 25, 800);
        System.out.println(e.name + " Salary: "
                           + e.calculateSalary());

        e = new Intern(103, "Kumar");
        System.out.println(e.name + " Salary: "
                           + e.calculateSalary());
    }
}