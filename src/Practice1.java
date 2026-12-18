public class Practice1 {
    public static void main(String[] args) {
        //to check even and odd
        int nums = 11;
        if (nums % 2 == 0) {
            System.out.println(nums + " is even");
        } else {
            System.out.println(nums + " is odd");
        }

        //to check largest number
        int nums1 = 10, nums2 = 12, nums3 = 13;

        if(nums1 > nums2 && nums1 > nums3) {
            System.out.println(nums1 + " is largest");
        } else if(nums2 > nums1 && nums2 > nums3) {
            System.out.println(nums2 + " is largest");
        } else {
            System.out.println(nums3 + " is largest");
        }
    }
}
