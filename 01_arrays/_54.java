
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

class Solution {

    public List<Integer> spiralOrder(int[][] matrix) {

        int top = 0, bottom = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;

        List<Integer> spiral = new ArrayList<>();

        while (top <= bottom && left <= right) {

            // Traverse left to right
            for (int i = left; i <= right; i++) {
                spiral.add(matrix[top][i]);
            }
            top++;

            // Traverse top to bottom
            for (int j = top; j <= bottom; j++) {
                spiral.add(matrix[j][right]);
            }
            right--;

            // Traverse right to left
            if (top <= bottom) {
                for (int k = right; k >= left; k--) {
                    spiral.add(matrix[bottom][k]);
                }
                bottom--;
            }

            // Traverse bottom to top
            if (left <= right) {
                for (int l = bottom; l >= top; l--) {
                    spiral.add(matrix[l][left]);
                }
                left++;
            }
        }

        return spiral;
    }

    public static void main(String[] args) {

        Solution sol = new Solution();

        int[][] arr1 = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        assert sol.spiralOrder(arr1).equals(
            Arrays.asList(1, 2, 3, 6, 9, 8, 7, 4, 5)
        );

        int[][] arr2 = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}
        };

        assert sol.spiralOrder(arr2).equals(
            Arrays.asList(1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7)
        );

        System.out.println("All test cases passed!");
    }
}
