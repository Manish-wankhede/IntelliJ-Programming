package Lec;

public class NotificationExample{
    public static void main(String[] args) {
        NotificationService emailService = new EmailServices("user@example.com");
        NotificationService smsService = new SMSNotificationService("+1234567890");

        emailService.sendNotification("Hello this is an email notification");
        smsService.sendNotification("Hi there, this is a SMS notification");

        emailService.subscribeTopic("News");
        smsService.subscribeTopic("Alerts");
    }
}
