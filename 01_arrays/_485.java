
class Solution {

    public int findMaxConsecutiveOnes(int[] nums) {

        int large = 0;
        int ones = 0;

        for (int num : nums) {

            if (num == 1) {
                ones++;
            } else {
                large = Math.max(large, ones);
                ones = 0;
            }
        }

        large = Math.max(large, ones);

        return large;
    }

    public static void main(String[] args) {

        Solution sol = new Solution();

        assert sol.findMaxConsecutiveOnes(new int[]{1, 1, 0, 1, 1, 1}) == 3;

        assert sol.findMaxConsecutiveOnes(new int[]{1, 0, 1, 1, 0, 1}) == 2;

        System.out.println("All test cases passed!");
    }
}
