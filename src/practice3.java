public class practice3 {
    public static void main(String[] args) {
        //palindrome
        int nums = 1111, rem = 0, rev = 0, temp = nums;

        while(temp != 0) {
            rem = temp % 10;
            rev = rev * 10 + rem;
            temp = temp /10;
        }

        System.out.println("Rev: " + rev);
        if(nums == rev) {
            System.out.println(nums + " is palindrome");
        } else {
            System.out.println(nums + " isnt palindrome");
        }
    }
}
