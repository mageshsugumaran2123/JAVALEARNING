 
class FundTransfer {

    double balance = 500000;

    // 1. NEFT Transfer
    public void transfer(long accountNumber, double amount) {

        if (amount <= balance) {
            balance = balance - amount;

            System.out.println("NEFT Transfer Successful");
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Transferred Amount: " + amount);
            System.out.println("Transaction Fee: Rs. 0");
            System.out.println("Remaining Balance: " + balance);
        } 
        else {
            System.out.println("Insufficient Balance");
        }
    }

    // 2. UPI Transfer
    public void transfer(String upiId, double amount) {

        if (amount > 100000) {
            System.out.println("UPI Transfer Rejected");
            System.out.println("Maximum Limit is Rs. 1,00,000");
        } 
        else if (amount <= balance) {
            balance = balance - amount;

            System.out.println("UPI Transfer Successful");
            System.out.println("UPI ID: " + upiId);
            System.out.println("Transferred Amount: " + amount);
            System.out.println("Remaining Balance: " + balance);
        } 
        else {
            System.out.println("Insufficient Balance");
        }
    }

    // 3. IMPS / NEFT Transfer
    public void transfer(long accountNumber, double amount,
                         boolean isImmediate) {

        if (isImmediate == true) {

            double gst = 5 * 18 / 100.0;
            double totalCharge = 5 + gst;
            double totalAmount = amount + totalCharge;

            if (totalAmount <= balance) {
                balance = balance - totalAmount;

                System.out.println("IMPS Transfer Successful");
                System.out.println("Account Number: " + accountNumber);
                System.out.println("Transferred Amount: " + amount);
                System.out.println("Additional Charge: Rs. " + 5);
                System.out.println("GST (18%): Rs. " + gst);
                System.out.println("Total Deduction: Rs. " + totalAmount);
                System.out.println("Remaining Balance: " + balance);
            } 
            else {
                System.out.println("Insufficient Balance");
            }
        } 
        else {
            System.out.println("Immediate Transfer is False");
            System.out.println("Processing through NEFT...");
            transfer(accountNumber, amount);
        }
    }

    // 4. Mobile Wallet Transfer
    public void transfer(String mobileNumber, int amount) {

        if (amount <= balance) {
            balance = balance - amount;

            System.out.println("Mobile Wallet Transfer Successful");
            System.out.println("Mobile Number: " + mobileNumber);
            System.out.println("Transferred Amount: " + amount);
            System.out.println("Remaining Balance: " + balance);
        } 
        else {
            System.out.println("Insufficient Balance");
        }
    }
}

public class SmartBanking {

    public static void main(String[] args) {

        FundTransfer obj = new FundTransfer();

        System.out.println("Initial Balance: " + obj.balance);

        System.out.println("\n--- NEFT TRANSFER ---");
        obj.transfer(1234567890L, 10000.0);

        System.out.println("\n--- UPI TRANSFER ---");
        obj.transfer("gokul@upi", 5000.0);

        System.out.println("\n--- IMPS TRANSFER ---");
        obj.transfer(9876543210L, 20000.0, true);

        System.out.println("\n--- MOBILE WALLET TRANSFER ---");
        obj.transfer("9876543210", 2000);
    }
}