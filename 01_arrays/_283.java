
import java.util.Arrays;

class Solution {

    public static void moveZeroes(int[] nums) {

        int j = 0;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] != 0) {
                nums[j++] = nums[i];
            }
        }

        for (; j < nums.length; j++) {
            nums[j] = 0;
        }
    }

    public static void main(String[] args) {

        int[] arr1 = {0, 1, 0, 3, 12};
        moveZeroes(arr1);

        assert Arrays.equals(arr1, new int[]{1, 3, 12, 0, 0});

        int[] arr2 = {0};
        moveZeroes(arr2);

        assert Arrays.equals(arr2, new int[]{0});

        int[] arr3 = {1, 2, 3};
        moveZeroes(arr3);

        assert Arrays.equals(arr3, new int[]{1, 2, 3});

        System.out.println("All test cases passed!");
    }
}
