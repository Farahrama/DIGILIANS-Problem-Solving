import java.util.Scanner;

public class Count_available_seats {
    public static void main(String[] args) {
        int count = 0;
        Scanner input = new Scanner(System.in);
        for (int i = 0; i < 4; i++) {
            int nums = input.nextInt();
            if (nums >= 3)
                count += 1;
        }
        System.out.println("Available rows: " + count);
    }

}
