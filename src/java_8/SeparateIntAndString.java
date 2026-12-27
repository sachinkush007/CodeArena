package java_8;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SeparateIntAndString {
    static void main() {
        List<String> list = Arrays.asList("Shubh", "11", "Bat", "Cat", "54", "Rat");

        Map<String, List<String>> map = list.stream().collect(Collectors.groupingBy(e -> e.matches("\\d+") ? "Integer" : "String"));
        System.out.println(map);

        map.forEach(
                (k, v) -> {
                    System.out.println(k + ":" + v);
                }
        );


        List<Integer> collect = list.stream().filter(e -> e.matches("\\d+")).map(e -> Integer.parseInt(e)).collect(Collectors.toList());
        System.out.println(collect);
    }
}
