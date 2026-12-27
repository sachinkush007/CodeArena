package leetcode;

import java.util.*;
import java.util.stream.Collectors;

public class ThreeSum {

    public static void twoSumHelper(int f, int[] nums, List<List<Integer>> resultList){
        int i=f+1;
        int j=nums.length-1;
        while(i<j){
            int sum=nums[f]+nums[i]+nums[j];
            if(sum>0){
                j--;
            } else if (sum<0) {
                i++;
            }
            else {
                resultList.add(Arrays.asList(nums[f], nums[i], nums[j]));
                i++;
                j--;

                while (i < j && nums[i] == nums[i - 1]) {
                    i++;
                }
                while (i < j && nums[j] == nums[j + 1]) {
                    j--;
                }
            }
        }

    }
    public static List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);

        List<List<Integer>>resultList=new ArrayList<>();

        for(int f=0;f<nums.length;f++){
            if(nums[f]>0){
                break;
            }
            if(f==0 || nums[f]!=nums[f-1]){
                twoSumHelper(f,nums,resultList);
            }
        }

        return resultList;

    }
    static void main() {
        int [] nums = {-1,0,1,2,-1,-4};
        System.out.println(threeSum(nums));

    }
}
