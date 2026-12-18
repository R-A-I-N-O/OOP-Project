package notification;

import model.Customer;

public class SmsNotification implements NotificationChannel {

    @Override
    public void send(Customer recipient,String message) {

        System.out.println("SMS Notification: " + message);

    }

}
