interface Notification {
    void send();
}

class EmailNotification implements Notification {
     @Override
    public void send() {
        System.out.println("This is a email notification");
    }
}

class SmsNotification implements Notification {
     @Override
    public void send() {
        System.out.println("This is a sms notification");
    }
}

class WhatsAppNotification implements Notification {
     @Override
    public void send() {
        System.out.println("This is a whatsApp notification");
    }
}

class NotificationService {
    private final Notification notification;

    NotificationService(Notification notification) {
        this.notification = notification;
    }

    public void send() {
        notification.send();
    }
}



public class main {
    public static void main(String[] args) {
        NotificationService s1 = new NotificationService(new SmsNotification());
        s1.send();
    }
}
