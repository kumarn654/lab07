class PushNotification extends Notification{
    @Override
    void send() {
        System.out.println("Send Notification Yourself");
    }
}

class SMSNotification extends Notification{
    @Override
    void send() {
        System.out.println("SMS is a sim message");
    }
}
class EmailNotification extends Notification{
    @Override
    void send() {
        System.out.println("Email is digital way of sending message");
    }
}

public class Notification {
    void send(){

    }
    public static void main(String[] args){
        Notification EN = new EmailNotification();  // en stands for email notificatiosn

        Notification PN = new PushNotification(); // pn stands for push notification
        Notification SMS = new SMSNotification();
        EN.send();
        PN.send();
        SMS.send();
    }
}
