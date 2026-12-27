package arrays;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Collectors;

public class MergeTwoArray {

    public static void mergeUsingInbuiltSort(int[] nums1, int m, int[] nums2, int n) {

        for (int i = 0; i < n; i++) {
            nums1[m + i] = nums2[i];
        }
        Arrays.sort(nums1);
        System.out.println(Arrays.toString(nums1));
    }

    public static void merge(int[] nums1, int m, int[] nums2, int n) {

        int left = m - 1;
        int right = n - 1;
        int k = m + n - 1;
        while (right >= 0 && left >= 0) {
            if (nums1[left] > nums2[right]) {
                nums1[k] = nums1[left];
                left--;
            } else {
                nums1[k] = nums2[right];
                right--;
            }
            k--;
        }

        while(right>=0){
            nums1[k]=nums2[right];
            right--;
            k--;
        }
        System.out.println(Arrays.toString(nums1));
    }

    static void main() {
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        int m = 3;
        int[] nums2 = {2, 5 , 6};
        int n = 3;
//        MergeTwoArray.mergeUsingInbuiltSort(nums1, m, nums2, n);

        System.out.println("Two pointer Approach");

        MergeTwoArray.merge(nums1, m, nums2, n);
    }
}
