class BankAccount {

    int accountNumber;
    double balance;

    static double interestRate = 6.0;

    BankAccount(int accountNumber, double balance) {

        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    static void changeRate(double rate) {

        interestRate = rate;
    }

    static double calculateInterest(double balance) {

        return balance * interestRate / 100;
    }

    void display() {

        System.out.println(
            "Account: " + accountNumber +
            " Balance: " + balance +
            " Interest: " + calculateInterest(balance)
        );
    }

    public static void main(String[] args) {

        BankAccount a1 = new BankAccount(1001, 10000);
        BankAccount a2 = new BankAccount(1002, 20000);

        System.out.println("Before Rate Change");

        a1.display();
        a2.display();

        BankAccount.changeRate(8.0);

        System.out.println("After Rate Change");

        a1.display();
        a2.display();

        BankAccount a3 = new BankAccount(1003, 30000);

        a3.display();

        System.out.println(
            "Interest for 5000: " +
            BankAccount.calculateInterest(5000)
        );
    }
}