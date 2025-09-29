package Lec;

public class EmailServices implements NotificationService{

    private String email;

    public EmailServices(String email){
        this.email = email;
    }
    @Override
    public void sendNotification(String message) {
        System.out.println("Sending email Notification to " + email);
    }

    @Override
    public void subscribeTopic(String topic) {
        System.out.println("Subscribe " + email + " to email notification for topic: " + topic);
    }
}
