package java_8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MostFrequentCharacter {
    static void main() {
        String str = "aaabbbbccccddddeeaaa";
        char[] ch = str.toCharArray();

        Map<Character, Long> map = str.chars().mapToObj(c -> (char) c).collect(
                Collectors.groupingBy(Function.identity(), Collectors.counting())
        );

        System.out.println(map);

        Character first =
                map.entrySet().stream().max(Map.Entry.comparingByValue())
                        .filter(e->e.getValue()>0)
                                .map(e->e.getKey())
                                        .orElse(null);


        System.out.println(first);
    }
}
