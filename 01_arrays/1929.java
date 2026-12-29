
import java.util.Arrays;
 class _1929 {

    public int[] getConcatenation(int[] nums) {

        int n = nums.length;

        // Create an array of size 2*n
        int[] ans = Arrays.copyOf(nums, 2 * n);

        // Copy nums into the second half
        System.arraycopy(nums, 0, ans, n, n);

        return ans;
    }

    public static void main(String[] args) {
_1929 obj = new _1929();

        int[] nums = {1, 2, 1};

        int[] result = obj.getConcatenation(nums);

        System.out.println("Original Array: " + Arrays.toString(nums));
        System.out.println("Concatenated Array: " + Arrays.toString(result));
    }
}
