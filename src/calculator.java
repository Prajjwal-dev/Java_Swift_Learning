import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
        int nums1 = 15, nums2 = 10;
        System.out.println("Menu: ");
        System.out.println("1.Add");
        System.out.println("2.Subtract");
        System.out.println("3.Multiply");
        System.out.println("4.Divide");
        System.out.println("Enter your choice: ");
        Scanner sc = new Scanner(System.in);
        int ch = sc.nextInt();

        switch (ch) {
            case 1:
                int sum = nums1 + nums2;
                System.out.println("Sum: " + sum);
                break;

            case 2:
                int diff = nums1 - nums2;
                System.out.println("Differencce: " + diff);
                break;

            case 3:
                int product = nums1 * nums2;
                System.out.println("Product: " + product);
                break;

            case 4:
                int quotient = nums1 / nums2;
                System.out.println("Quotient: " + quotient);
                break;

            default:
                System.out.println("Wrong Input!!");
        }
    }
}
