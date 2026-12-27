package java_8;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class FindDuplicateElements {
    static void main() {

        int[] arr = {10, 20, 30, 20, 40, 10, 50, 30};
        List<Integer> list = Arrays.asList(10, 20, 30, 20, 40, 10, 50, 30);

        Map<Integer, Long> map =
                Arrays.stream(arr).boxed().collect(Collectors.groupingBy(e -> e, Collectors.counting()));
        System.out.println("Occurrence: " + map);

        Set<Integer> set =
//                list.stream().collect(Collectors.groupingBy(e -> e, Collectors.counting())).
                       map.entrySet().stream().filter(e -> e.getValue() > 1).
                        map(e -> e.getKey()).collect(Collectors.toSet());

        System.out.println("Duplicates: " + set);
    }
}
