
class Solution {

    public int maxSubArray(int[] nums) {

        int maxSum = nums[0];
        int currentSum = nums[0];

        for (int i = 1; i < nums.length; i++) {

            currentSum = Math.max(nums[i], currentSum + nums[i]);

            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {

        Solution sol = new Solution();

        assert sol.maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}) == 6;

        assert sol.maxSubArray(new int[]{1}) == 1;

        assert sol.maxSubArray(new int[]{5, 4, -1, 7, 8}) == 23;

        assert sol.maxSubArray(new int[]{-1, -2, -3}) == -1;

        System.out.println("All test cases passed!");
    }
}
