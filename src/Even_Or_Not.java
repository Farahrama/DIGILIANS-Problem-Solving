public class Even_Or_Not {
    public static void main(String[] args) {
    int num = 5;
    boolean result = Even_Or_Odd(num);
        System.out.println(result);
    }
    public static boolean Even_Or_Odd(int num){
        if (num % 2 == 0)
            return true;
        else
            return false;
    }
}
