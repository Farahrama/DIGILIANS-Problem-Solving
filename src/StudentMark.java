import java.util.Scanner;

public class StudentMark {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int mark = input.nextInt();
        if(mark >= 50)
            System.out.println("Pass");
        else
            System.out.println("Fail");
    }
}
