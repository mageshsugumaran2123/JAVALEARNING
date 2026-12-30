abstract class BankAccount {

    final int accountNumber;
    static final double MIN_BALANCE = 500;

    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        }
    }

    abstract void withdraw(double amount);

    void display() {
        System.out.println("Account: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int number, double balance) {
        super(number, balance);
    }

    void withdraw(double amount) {
        if (amount > 0 && balance - amount >= MIN_BALANCE) {
            balance -= amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Minimum balance required");
        }
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int number, double balance) {
        super(number, balance);
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Invalid amount or insufficient balance");
        }
    }
}

public class BankingSystem {
    public static void main(String[] args) {

        BankAccount s = new SavingsAccount(1001, 2000);
        BankAccount c = new CurrentAccount(1002, 2000);

        s.deposit(500);
        s.withdraw(2200);
        s.display();

        c.withdraw(1800);
        c.display();
    }
}