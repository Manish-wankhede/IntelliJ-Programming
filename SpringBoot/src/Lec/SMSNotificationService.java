package Lec;

public class SMSNotificationService implements NotificationService{
    private String phoneNumber;

    public SMSNotificationService(String phoneNumber){
        this.phoneNumber = phoneNumber;
    }

    public void sendNotification(String message){
        System.out.println("Sending notification to " + phoneNumber);
    }

    @Override
    public void subscribeTopic(String topic) {
        System.out.println("subscribed " + phoneNumber + " to email notification for topic: " + topic);
    }
}
