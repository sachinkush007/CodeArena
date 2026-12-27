package leetcode;

import java.util.Arrays;

public class Palindrome {
    public static boolean isPalindrome(String s) {
        String str = s.toLowerCase();
        char[] ch = str.toCharArray();
        System.out.println(Arrays.toString(ch));

        int left = 0;
        int right = ch.length - 1;
//        boolean result =true;

        while (left < right) {
            if (ch[left] != ch[right]) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    static void main() {
        String s = "Race a car";
        System.out.println(s);
        System.out.println(isPalindrome(s));
    }
}
