package java_8;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class FirstNonRepeatingChar {
    static void main() {
        String str="swiss";
      Character map= str.chars().mapToObj(c->(char) c).collect(Collectors.groupingBy(
                e->e,()->new LinkedHashMap<>(),Collectors.counting()
        )).entrySet()
              .stream().filter(e->e.getValue()==1)
              .map(e->e.getKey()).
              findFirst().orElse(null);

        System.out.println(map);
    }
}
