class Notification {
    protected void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}
class EmailNotification extends Notification {
    public void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
    public void sendNotification(Object message) {
        System.out.println("Email Notification (Object): " + message);
    }
}
class SMSNotification extends Notification {
    public void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}
class PushNotification extends Notification {
    public void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}
public class NotificationSystem {
    static void notifyUser(Notification notification, String message) {
        notification.sendNotification(message);
    }
    public static void main(String[] args) {
        Notification[] notifications = {
            new EmailNotification(),
            new SMSNotification(),
            new PushNotification()
        };
        for (Notification n : notifications) {
            notifyUser(n, "Your account update is available.");
        }
        System.out.println("\nDifferent parameter type means overloading:");
        EmailNotification email = new EmailNotification();
        email.sendNotification((Object) "Hello");
    }
}