package java_8;

import java.util.LinkedHashMap;
import java.util.stream.Collectors;

public class FirstNonRepeatedCharacter {
    static void main() {
        String str = "swiss";
        String str2 = "Java articles are Awesome";

        Character result = str.chars()
                .mapToObj(e -> (char) e)
                .collect(Collectors.groupingBy(
                        e -> e,
                        LinkedHashMap::new,
                        Collectors.counting()
                ))
                .entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .map(e -> e.getKey())
                .findFirst()
                .orElse(null);

        System.out.println(result);
    }
}
