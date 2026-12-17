import java.util.Scanner;
public class Delivery_Time {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int delivery_time;
    delivery_time = sc.nextInt();
    if (delivery_time < 0)
        System.out.println("Invalid Time");
    if (delivery_time >= 0 && delivery_time <= 30)
        System.out.println("On time");
    else if (delivery_time >= 31 && delivery_time <= 60)
        System.out.println("Slight delay");
    else if (delivery_time > 60)
        System. out.println("Late");
    }





}

