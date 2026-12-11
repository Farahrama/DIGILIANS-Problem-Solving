import java.util.Scanner;

public class Login_or_not {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean status = input.nextBoolean();
        if(status)
            System.out.println("The user is logged in");
        else
            System.out.println("The user is not logged in");

    }
}
