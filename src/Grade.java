import java.util.Scanner;

public class Grade {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int gradeS = input.nextInt();
        if (gradeS >= 90)
            System.out.println("A");
        else if(gradeS >= 80)
            System.out.println("B");
        else if(gradeS >= 70)
            System.out.println("C");
        else
            System.out.println("F");

    }
}
