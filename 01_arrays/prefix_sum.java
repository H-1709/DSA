
public class prefix_sum {

    public static int prefixSum(int[] arr, int startIndex, int endIndex) {

        for (int index = 1; index < arr.length; index++) {
            arr[index] = arr[index - 1] + arr[index];
        }

        if (startIndex == 0) {
            return arr[endIndex];
        } else {
            return arr[endIndex] - arr[startIndex - 1];
        }
    }

    public static void main(String[] args) {

        System.out.println(prefixSum(new int[]{2, 4, 6, 8, 10}, 0, 2));

        System.out.println(prefixSum(new int[]{2, 4, 6, 8, 10}, 1, 3));

        System.out.println(prefixSum(new int[]{2, 4, 6, 8, 10}, 2, 4));
    }
}
