public class Array_Sum {
    public static void main(String[] args) {
        double[] nums ={1.22, 3.33, 5.55, 6.66};
        double result = Array(nums);
        System.out.println(result);
    }
    public static double Array(double nums[]){
        double sum = 0;
        for(int i =0; i <= nums.length -1 ; i++)
            sum += nums[i];
        return sum;

    }
}
