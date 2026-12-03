
class TransferFund {
    double balance = 200000;
// 1. NEFT Transfer
    void Transfer(long accountNumber, double amount) {

        System.out.println("NEFT Transfer");

        if (amount <= 0) {
            System.out.println("Invalid Amount");
        }
        else if (balance >= amount) {
            balance = balance - amount;

            System.out.println("Account Number: " + accountNumber);
            System.out.println("Transferred Amount: Rs." + amount);
            System.out.println("Transaction Fee: Rs.0");
            System.out.println("Remaining Balance: Rs." + balance);
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }

    // 2. UPI Transfer
    void Transfer(String upiId, double amount) {

        System.out.println("UPI Transfer");

        if (amount > 100000) {
            System.out.println("Amount Rejected");
        }
        else if (amount <= 0) {
            System.out.println("Invalid Amount");
        }
        else if (balance >= amount) {
            balance = balance - amount;

            System.out.println("UPI ID: " + upiId);
            System.out.println("Transferred Amount: Rs." + amount);
            System.out.println("Remaining Balance: Rs." + balance);
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }

    // 3. IMPS / NEFT Transfer
    void Transfer(long accountNo, double amount,
                  boolean isImmediate) {

        if (isImmediate) {

            System.out.println("IMPS Transfer");

            double fee = 5;
            double gst = fee * 18 / 100;
            double totalFee = fee + gst;
            double totalAmount = amount + totalFee;

            if (amount <= 0) {
                System.out.println("Invalid Amount");
            }
            else if (balance >= totalAmount) {

                balance = balance - totalAmount;

                System.out.println("Account Number: " + accountNo);
                System.out.println("Transferred Amount: Rs." + amount);
                System.out.println("Transaction Fee: Rs." + fee);
                System.out.println("GST: Rs." + gst);
                System.out.println("Total Deduction: Rs." + totalAmount);
                System.out.println("Remaining Balance: Rs." + balance);
            }
            else {
                System.out.println("Insufficient Balance");
            }
        }
        else {
            System.out.println("Standard NEFT Transfer");
            Transfer(accountNo, amount);
        }
    }

    // 4. Mobile Wallet Transfer
    void Transfer(String mobileNo, int amount) {

        System.out.println("Mobile Wallet Transfer");

        if (amount <= 0) {
            System.out.println("Invalid Amount");
        }
        else if (balance >= amount) {

            balance = balance - amount;

            System.out.println("Mobile Number: " + mobileNo);
            System.out.println("Transferred Amount: Rs." + amount);
            System.out.println("Remaining Balance: Rs." + balance);
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }

    public static void main(String[] args) {

        TransferFund obj = new TransferFund();

        System.out.println("Initial Balance: Rs." + obj.balance);
        System.out.println("--------------------------");

        obj.Transfer(123456789L, 5000.0);

        System.out.println("--------------------------");

        obj.Transfer("magesh@upi", 50000.0);

        System.out.println("--------------------------");

        obj.Transfer(987654321L, 10000.0, true);

        System.out.println("--------------------------");

        obj.Transfer(987654321L, 20000.0, false);

        System.out.println("--------------------------");

        obj.Transfer("9876543210", 2000);

        System.out.println("--------------------------");
        System.out.println("Final Balance: Rs." + obj.balance);
    }
}
