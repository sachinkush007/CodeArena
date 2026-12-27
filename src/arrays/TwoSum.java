package arrays;

import java.util.Arrays;

public class TwoSum {
    static void main() {
        int[] arr = {2, 7, 6, 3, 11, 15};
        int target = 9;
        int[] num = new int[2];

        for (int i = 0; i < arr.length; i++) {
            int substract = target - arr[i];
            for (int j = i + 1; j < arr.length; j++) {
                if (substract == arr[j]) {
                    num[0] = arr[i];
                    num[1] = arr[j];
                    System.out.println(arr[i] + "," + arr[j]);
                }
            }
        }
//        System.out.println(Arrays.toString(num));
    }
}
