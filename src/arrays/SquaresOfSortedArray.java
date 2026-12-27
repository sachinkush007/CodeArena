package arrays;

import java.util.Arrays;

public class SquaresOfSortedArray {
    public static int[] sortedSquares(int[] nums) {
        int arr[] = new int[nums.length];
        int left = 0;
        int right = nums.length - 1;
        int k = nums.length - 1;

        while (right >= left) {
            int leftSquare = nums[left] * nums[left];
            int rightSquare = nums[right] * nums[right];

            if (leftSquare > rightSquare) {
                arr[k] = leftSquare;
                left++;

            } else {
                arr[k] = rightSquare;
                right--;

            }
            k--;
        }
        return arr;
    }

    static void main() {
        int[] nums = {-4, -1, 0, 3, 10};
        System.out.println(Arrays.toString(sortedSquares(nums)));
    }
}
