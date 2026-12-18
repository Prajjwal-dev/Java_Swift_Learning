public class practice2 {
    public static void main(String[] args) {
        //sum of digits of number
        int nums = 1234, rem = 0, sum = 0;

        while(nums != 0) {
            rem = nums % 10;
            sum = sum + rem;
            nums = nums / 10;
        }

        System.out.println("The sum of digits of number is: " + sum);

    }
}
