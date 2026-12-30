abstract class Employee {

    final String policyCode;
    int absentDays;

    Employee(String policyCode) {
        this.policyCode = policyCode;
    }

    void recordAttendance(int absentDays) {
        this.absentDays = absentDays;
    }

    abstract double calculateDeduction();

    void report() {
        System.out.println("Policy: " + policyCode);
        System.out.println("Absent days: " + absentDays);
        System.out.println("Deduction: " +
            calculateDeduction());
    }
}

class PermanentEmployee extends Employee {

    PermanentEmployee(String code) {
        super(code);
    }

    @Override
    double calculateDeduction() {
        return absentDays * 500;
    }
}

class ContractEmployee extends Employee {

    ContractEmployee(String code) {
        super(code);
    }

    @Override
    double calculateDeduction() {
        return absentDays * 800;
    }
}

public class eas {
    public static void main(String[] args) {

        Employee e1 = new PermanentEmployee("P101");
        Employee e2 = new ContractEmployee("C101");

        e1.recordAttendance(3);
        e2.recordAttendance(3);

        e1.report();
        e2.report();
    }
}