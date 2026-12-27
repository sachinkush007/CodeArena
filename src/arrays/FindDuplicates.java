package arrays;

import java.util.*;

public class FindDuplicates {

    public static int findFirstDuplicate(List<Integer> list) {
        Set<Integer> set = new LinkedHashSet<>();
        for (Integer i : list) {
            if (!set.add(i)) {
                return i;
            }
        }
        return 0;
    }

    public static void findDuplicates(List<Integer> list) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (Integer i : list) {
            if (!map.containsKey(i)) {
                map.put(i, 1);
            } else {
                map.put(i, map.get(i) + 1);
            }
        }
        System.out.println(map);

        Set<Map.Entry<Integer, Integer>> entrySet = map.entrySet();
        for (Map.Entry<Integer, Integer> entry : entrySet) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + "::" + entry.getValue());
//                break;
            }
        }
    }

    static void main() {
        List<Integer> list = Arrays.asList(10, 20, 30, 20, 40, 10, 50, 30);

        findDuplicates(list);
        int findFirstDuplicate = findFirstDuplicate(list);
        System.out.println("FirstDuplicate: " + findFirstDuplicate);

    }
}
