public class Sum_Even {
    public static void main(String[] args) {
    int x = 5;
    int y = 10;
    Sum_Even sum = new Sum_Even();
    int num = sum.Sum_even(x, y);
        System.out.println(num);
    }
    public int Sum_even(int x, int y) {
        int sum = 0;
        for (int i = x; i <= y; i++) {
            if (i % 2 == 0) {
                sum += i;
            }

        }
        return sum;

    }}
