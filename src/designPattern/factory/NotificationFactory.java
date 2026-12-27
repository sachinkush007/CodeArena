package designPattern.factory;

public class NotificationFactory {
    public static Notification createNotification(String type){

        if(type.equalsIgnoreCase("Email")){
            return new EmailNotification();
        }
        if (type.equalsIgnoreCase("SMS")){
            return new SmsNotification();
        }

        throw new IllegalArgumentException("Unknown Notification Type");
    }

    static void main() {
        Notification notification= NotificationFactory.createNotification("SMS");
        notification.send();
    }
}
