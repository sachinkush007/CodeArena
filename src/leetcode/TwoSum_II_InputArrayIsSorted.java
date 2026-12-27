package leetcode;

import java.util.Arrays;

public class TwoSum_II_InputArrayIsSorted {

    public static int[] twoSum(int[] nums, int target) {
        int left=0;
        int right= nums.length-1;

        while(right>left){
            int sum=nums[right]+nums[left];

            if(sum>target){
                right--;
            } else if (sum<target) {
                left--;
            }
            else {
                return new int[]{
                        left+1,
                        right+1
                };
            }
        }
        return new int[]{-1,-1};
    }

    static void main() {
      int []  numbers = {2,7,11,15};
      int target = 9;

        System.out.println(Arrays.toString(twoSum(numbers, target)));
    }
}
