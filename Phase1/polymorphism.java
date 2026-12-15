package Phase1;

class NotificationService {
    public void notifyUser(Notification notification, String msg) {
        notification.send(msg);
    }
}

abstract class Notification {
    public abstract void send(String message);
}

class EmailNotification extends Notification {
    @Override
    public void send(String message) {
        System.out.println("Email Notification : " + message);
    }
}

class SMSNotification extends Notification {
    @Override
    public void send(String message) {
        System.out.println("SMS Notification : " + message);
    }
}

class PushNotification extends Notification {
    @Override
    public void send(String message) {
        System.out.println("Push Notification : " + message);
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        NotificationService x = new NotificationService();
        x.notifyUser(new EmailNotification(), "Done h bhai");
        x.notifyUser(new SMSNotification(), "Done h bhai");
        x.notifyUser(new PushNotification(), "Done h bhai");
    }
}
