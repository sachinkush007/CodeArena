package string;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MostImpinterviewDSAQues {

    public static String revWord(String s) {
        String result = "", word = "";
        //Java is awesome
        //    i

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != ' ') {
                word = s.charAt(i) + word;
            } else {
                result = result + word + " ";
                word = "";
            }
        }
        return result + word;
    }

    public static String revString(String str) {
        String rev = "";
        int i = 0;
        int j = str.length() - 1;
        while (j >= 0) {
            rev = rev + str.charAt(j);
            i++;
            j--;
        }
        return rev;
    }

    // Find pairs in an array that sum to a target.

    public static int[] twoSum(int [] arr,int target){
        Map<Integer,Integer>map=new HashMap<>();
//        2 6 3 7 11   t=9 f=6
//            i
        for(int i=0;i<arr.length;i++){
           int find= target-arr[i];
           if(map.containsKey(find)){
               return new int[] {map.get(find),i};
           }
           map.put(arr[i],i);
        }
        return null;
    }

    static void main() {
        String str = "REVERSE";
        String s = "Java is awesome";

        System.out.println(revString(str));
        System.out.println(revWord(s));

        int[] arr = {2, 6, 11, 7, 15,11};
        int target = 9;
        System.out.println(Arrays.toString(twoSum(arr,target)));
    }
}
