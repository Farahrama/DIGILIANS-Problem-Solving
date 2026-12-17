public class From_X_Y {
    public static void main(String[] args) {
        int x = 5;
        int y = 10;
       From_X_Y f = new From_X_Y();
       f.from_X_Y(x, y);
    }
    public void from_X_Y(int x, int y){
        for(int i = x;i <=y; i++)
            System.out.println(i);


    }
}
