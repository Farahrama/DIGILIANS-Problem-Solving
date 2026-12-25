package Assignment_6;

public class MainClass {
    public static void main(String[] args) {
        OrderCalculator o = new OrderCalculator();
        System.out.println(o.total(50, 3));
        System.out.println(o.total(50, 3, 20));
        Notification n = new EmailNotification();
        n.send();
        Notification s = new SmsNotification();
        s.send();
    }
}
