package arrays;

import java.util.HashSet;
import java.util.Set;

public class FirstMissingPositive {

    public static int firstMissingPositive(int[] arr) {

        Set<Integer> set = new HashSet<>();
        for (Integer i : arr) {
            if (i > 0) {
                set.add(i);
            }
        }

        int missing = 1;

        while (set.contains(missing)) {
            missing++;
        }
        return missing;
    }

    static void main(String[] args) {

        int[] arr = {3, 4, -1, 1};

        System.out.println(firstMissingPositive(arr));
    }
}
