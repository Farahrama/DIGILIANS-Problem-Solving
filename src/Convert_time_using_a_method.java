public class Convert_time_using_a_method {
    public static void main(String[] args) {
        int minutes1;
        int minutes;
        minutes= totalMinutes(1, 25);
        System.out.println(minutes);
        minutes1= totalMinutes(2, 10);
        System.out.println(minutes1);
        }
        public static int totalMinutes(int hours, int minutes){
            return((hours*60)+ minutes);
        }
}
