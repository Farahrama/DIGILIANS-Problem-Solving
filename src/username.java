import java.util.Scanner;

public class username
{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        char firstChar = name.charAt(0);
        System.out.println(firstChar);
    }
}
