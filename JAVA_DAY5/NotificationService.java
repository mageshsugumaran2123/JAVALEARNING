
import java.util.*;

// Parent Class
class Notification {
    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    void send() {
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);
    }
}

// Child Class 1
class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String recipient, String message,
                      String subject, boolean attachment) {

        super(recipient, message);
        this.subject = subject;
        this.attachment = attachment;
    }

    // Copy constructor
    EmailNotification(EmailNotification e) {
        super(e.recipient, e.message);
        this.subject = e.subject;
        this.attachment = e.attachment;
    }

    void send() {
        System.out.println("\n--- EMAIL NOTIFICATION ---");
        super.send();
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

// Child Class 2
class SMSNotification extends Notification {
    String phoneNumber;
    int characterLimit;

    SMSNotification(String recipient, String message,
                    String phoneNumber, int characterLimit) {

        super(recipient, message);
        this.phoneNumber = phoneNumber;
        this.characterLimit = characterLimit;
    }

    // Copy constructor
    SMSNotification(SMSNotification s) {
        super(s.recipient, s.message);
        this.phoneNumber = s.phoneNumber;
        this.characterLimit = s.characterLimit;
    }

    void send() {
        System.out.println("\n--- SMS NOTIFICATION ---");

        if (message.length() > characterLimit) {
            message = message.substring(0, characterLimit);
        }

        super.send();
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Character Limit: " + characterLimit);
    }
}

// Child Class 3
class PushNotification extends Notification {
    String deviceID;
    String priority;

    PushNotification(String recipient, String message,
                     String deviceID, String priority) {

        super(recipient, message);
        this.deviceID = deviceID;
        this.priority = priority;
    }

    // Copy constructor
    PushNotification(PushNotification p) {
        super(p.recipient, p.message);
        this.deviceID = p.deviceID;
        this.priority = p.priority;
    }

    void send() {
        System.out.println("\n--- PUSH NOTIFICATION ---");
        super.send();
        System.out.println("Device ID: " + deviceID);
        System.out.println("Priority: " + priority);
    }
}

// Main Class
public class NotificationService {
    public static void main(String[] args) {

        String recipient = "Akash";
        String message = "Your order has been shipped successfully!";

        EmailNotification email = new EmailNotification(
            recipient, message, "Order Update", true
        );

        SMSNotification sms = new SMSNotification(
            recipient, message, "9876543210", 25
        );

        PushNotification push = new PushNotification(
            recipient, message, "DEV101", "High"
        );

        // Creating copies while preserving channel details
        EmailNotification emailCopy = new EmailNotification(email);
        SMSNotification smsCopy = new SMSNotification(sms);
        PushNotification pushCopy = new PushNotification(push);

        // Sending all three notifications
        emailCopy.send();
        smsCopy.send();
        pushCopy.send();
    }
}
