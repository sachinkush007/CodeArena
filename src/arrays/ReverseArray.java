package arrays;

import java.util.Arrays;

public class ReverseArray {
    static void main() {
        int[] arr={1,5,2,5,6,3,8,9};

        int left=0;
        int right=arr.length-1;

        while (left<right){
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;

            left++;
            right--;
        }

        System.out.println(Arrays.toString(arr));
    }
}
