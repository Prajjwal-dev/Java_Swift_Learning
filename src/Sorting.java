
public class Sorting {

    public static void main(String[] args) {
        int[] nums = {34, 56, 12, 89};
        int temp;

        for(int i = 0; i < nums.length; i++) {
            for(int j = i + 1; j < nums.length; j++) {
                if(nums[i] > nums[j]) {
                    temp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = temp;
                }
            }
        }

        for(int num: nums) {
            System.out.println(num);
        }
    }
}

