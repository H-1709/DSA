
import java.util.Arrays;

class Solution {

    public void rotate(int[] nums, int k) {

        int n = nums.length;

        if (n == 1) {
            return;
        }

        k = k % n;

        int arr[] = Arrays.copyOfRange(nums, n - k, n);

        System.arraycopy(nums, 0, nums, k, n - k);

        System.arraycopy(arr, 0, nums, 0, arr.length);
    }

    public static void main(String[] args) {

        Solution sol = new Solution();

        int[] arr1 = {1, 2, 3, 4, 5, 6, 7};
        sol.rotate(arr1, 3);

        assert Arrays.equals(arr1, new int[]{5, 6, 7, 1, 2, 3, 4});

        int[] arr2 = {-1, -100, 3, 99};
        sol.rotate(arr2, 2);

        assert Arrays.equals(arr2, new int[]{3, 99, -1, -100});

        int[] arr3 = {1, 2};
        sol.rotate(arr3, 0);

        assert Arrays.equals(arr3, new int[]{1, 2});

        System.out.println("All test cases passed!");
    }
}
