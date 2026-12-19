class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    protected double withdraw(double amount) {

        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
        } else {
            System.out.println("Withdrawal rejected");
        }

        return balance;
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    public double withdraw(double amount) {

        if (amount > 0 && balance - amount >= 5000) {
            balance = balance - amount;
        } else {
            System.out.println("Minimum balance required: 5000");
        }

        return balance;
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    public double withdraw(double amount) {

        if (amount > 0 && balance - amount >= -50000) {
            balance = balance - amount;
        } else {
            System.out.println("Withdrawal rejected");
        }

        return balance;
    }
}

class SeniorCitizenAccount extends BankAccount {

    SeniorCitizenAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }
    public double withdraw(double amount) {

        if (amount > 0 && balance - amount >= -2000) {
            balance = balance - amount;
        } else {
            System.out.println("Withdrawal rejected");
        }

        return balance;
    }
}

public class bank {
    public static void main(String[] args) {

        BankAccount b;

        b = new SavingsAccount(101, 10000);
        System.out.println("Savings Balance: "
                           + b.withdraw(6000));

        b = new CurrentAccount(102, 10000);
        System.out.println("Current Balance: "
                           + b.withdraw(30000));

        b = new SeniorCitizenAccount(103, 10000);
        System.out.println("Senior Citizen Balance: "
                           + b.withdraw(12000));
    }
}