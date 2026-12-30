
import java.util.Arrays;

class Solution {

    public int[] runningSum(int[] nums) {

        for (int index = 1; index < nums.length; index++) {
            nums[index] = nums[index] + nums[index - 1];
        }

        return nums;
    }

    public static void main(String[] args) {

        Solution sol = new Solution();

        assert Arrays.equals(sol.runningSum(new int[]{1, 2, 3, 4}),
                new int[]{1, 3, 6, 10});

        assert Arrays.equals(sol.runningSum(new int[]{1, 1, 1, 1, 1}),
                new int[]{1, 2, 3, 4, 5});

        assert Arrays.equals(sol.runningSum(new int[]{3, 1, 2, 10, 1}),
                new int[]{3, 4, 6, 16, 17});

        System.out.println("All test cases passed!");
    }
}
