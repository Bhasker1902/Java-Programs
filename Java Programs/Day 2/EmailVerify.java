class Notification {
    String recipient;
    String message;
    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }
}
class Email extends Notification {
    String subject;
    boolean attachment;
    Email(String recipient, String message,
          String subject, boolean attachment) {
        super(recipient, message);
        this.subject = subject;
        this.attachment = attachment;
    }
    Email(Email obj) {
        this(obj.recipient, obj.message,
             obj.subject, obj.attachment);
    }
    void display() {
        System.out.println("Email Notification");
        System.out.println("Recipient: " + recipient);
        System.out.println("Subject: " + subject);
        System.out.println("Message: " + message);
        System.out.println("Attachment: " + attachment);
    }
}
class SMS extends Notification {
    String phone;
    int characterLimit;
    SMS(String recipient, String message,
        String phone, int limit) {
        super(recipient, message);
        this.phone = phone;
        characterLimit = limit;
    }
    SMS(SMS obj) {
        this(obj.recipient, obj.message,
             obj.phone, obj.characterLimit);
    }
    void display() {
        String shortMessage = message;
        if (message.length() > characterLimit) {
            shortMessage = message.substring(0, characterLimit);
        }
        System.out.println("SMS Notification");
        System.out.println("Recipient: " + recipient);
        System.out.println("Phone: " + phone);
        System.out.println("Message: " + shortMessage);
    }
}
class Push extends Notification {
    String deviceId;
    String priority;
    Push(String recipient, String message,
         String deviceId, String priority) {
        super(recipient, message);
        this.deviceId = deviceId;
        this.priority = priority;
    }
    Push(Push obj) {
        this(obj.recipient, obj.message,
             obj.deviceId, obj.priority);
    }
    void display() {
        System.out.println("Push Notification");
        System.out.println("Recipient: " + recipient);
        System.out.println("Device ID: " + deviceId);
        System.out.println("Priority: " + priority);
        System.out.println("Message: " + message);
    }
}
public class EmailVerify {
    public static void main(String[] args) {
        String msg = "Your order has been successfully delivered";
        Email e1 = new Email(
            "Arun", msg, "Order Update", true
        );
        SMS s1 = new SMS(
            "Arun", msg, "9876543210", 20
        );
        Push p1 = new Push(
            "Arun", msg, "DEVICE101", "High"
        );
        System.out.println("Original Notifications:\n");
        e1.display();
        System.out.println();
        s1.display();
        System.out.println();
        p1.display();
        System.out.println("\nCopied Email Notification:\n");
        Email e2 = new Email(e1);
        e2.display();
    }
}
