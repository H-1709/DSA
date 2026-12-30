
import java.util.Arrays;

class Solution {

    public void rotate(int[][] matrix) {

        int length = matrix.length;

        // Step 1: Transpose the matrix
        for (int i = 0; i < length - 1; i++) {
            for (int j = i + 1; j < length; j++) {

                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        // Step 2: Reverse each row
        for (int i = 0; i < length; i++) {

            int left = 0;
            int right = length - 1;

            while (left < right) {

                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;

                left++;
                right--;
            }
        }
    }

    public static void main(String[] args) {

        Solution sol = new Solution();

        int[][] arr1 = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        sol.rotate(arr1);

        assert Arrays.deepEquals(arr1, new int[][]{
            {7, 4, 1},
            {8, 5, 2},
            {9, 6, 3}
        });

        int[][] arr2 = {
            {5, 1, 9, 11},
            {2, 4, 8, 10},
            {13, 3, 6, 7},
            {15, 14, 12, 16}
        };

        sol.rotate(arr2);

        assert Arrays.deepEquals(arr2, new int[][]{
            {15, 13, 2, 5},
            {14, 3, 4, 1},
            {12, 6, 8, 9},
            {16, 7, 10, 11}
        });

        System.out.println("All test cases passed!");
    }
}
