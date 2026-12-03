
class Account {

    int accountNo;
    double balance;

    Account(int accountNo, double balance) {
        this.accountNo = accountNo;
        this.balance = balance;
    }

    // Main transfer method
    void transfer(double amount, Account to, String remark) {

        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        if (balance >= amount) {

            balance -= amount;
            to.balance += amount;

            System.out.println("Transferred: " + amount);
            System.out.println("Remark: " + remark);

        } else {
            System.out.println("Insufficient Balance");
        }
    }

    // Overload 1
    void transfer(double amount, Account to) {

        transfer(amount, to, "Normal Transfer");
    }

    // Overload 2
    void transfer(double amount, Account to, boolean notifyBySms) {

        transfer(amount, to,
                notifyBySms ? "SMS Notification Enabled"
                            : "SMS Notification Disabled");
    }

    // Overload 3
    void transfer(Account to, double amount) {

        transfer(amount, to, "Account Transfer");
    }

    void display() {

        System.out.println("\nAccount: " + accountNo);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {

        Account a1 = new Account(101, 10000);
        Account a2 = new Account(102, 5000);

        a1.transfer(1000, a2);
        a1.transfer(500, a2, "Rent Payment");
        a1.transfer(200, a2, true);

        a1.transfer(a2, 300);

        a1.display();
        a2.display();
    }
}