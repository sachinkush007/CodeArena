package java_8;

import java.util.*;
import java.util.stream.Collectors;

public class SecondHighestDistinctSalary {
    public static void main(String[] args) {
        List<Employee1> employees = Arrays.asList(
                new Employee1("A", "IT", 50000),
                new Employee1("B", "IT", 70000),
                new Employee1("C", "HR", 60000),
                new Employee1("D", "HR", 80000),
                new Employee1("E", "IT", 70000)
        );


        Map<String, Optional<Integer>> result = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee1::department,
                        Collectors.collectingAndThen(

                                Collectors.mapping(Employee1::salary,
                                        Collectors.toList()
                                ),
                                salaries -> salaries.stream()
                                        .distinct()
                                        .sorted(Comparator.reverseOrder())
                                        .skip(1)
                                        .findFirst()
                        )
                ));


        System.out.println( result);

        System.out.println("*****************************************");
        // Using simple loop and entrySet

        Map<String, List<Employee1>> grouped =
                employees.stream().collect(Collectors.groupingBy(Employee1::department));

       Set<Map.Entry<String,List<Employee1>>> entrySet =grouped.entrySet();
        System.out.println(entrySet);
//       .stream().map(Employee1::salary)
//               .distinct()
//               .sorted(Comparator.reverseOrder())
//               .skip(1)
//               .findFirst()
//               .get();

       for(Map.Entry<String,List<Employee1>> entry : entrySet){
           Integer secondHighest= entry.getValue().stream()
                   .map(Employee1::salary)
                   .distinct()
                   .sorted(Comparator.reverseOrder())
                   .skip(1)
                   .findFirst()
                   .get();

           System.out.println(entry.getKey() + " → " + secondHighest);

       }

    }
}

