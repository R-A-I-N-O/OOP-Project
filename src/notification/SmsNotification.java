package notification;

public class SmsNotification implements NotificationChannel {

    @Override
    public void send(String message) {

        System.out.println("SMS Notification: " + message);

    }

}
