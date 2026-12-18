import java.util.Scanner;

public class Practice {
    public static void main(String[] args) {
        //Check whether number is postive or negative
        int nums;
        System.out.print("Enter a number: ");
        Scanner sc = new Scanner(System.in);
        nums = sc.nextInt();

        if(nums > 0) {
            System.out.println(nums + " is a positive number");
        } else if (nums < 0){
            System.out.println(nums + " is a negative number`");
        } else {
            System.out.println(nums + " is zero");
        }
    }
}
