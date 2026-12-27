package java_8;

import java.util.*;
import java.util.stream.Collectors;

public class GroupingByExample {

    public static void basicGroupingBy(List<Employee> employees) {
        // groupingBy with default toList()
        Map<Integer, Set<Employee>> map = employees.stream().collect(Collectors.groupingBy(e -> e.getAge(), Collectors.toSet()));
        map.forEach((age, list) ->
                System.out.println("Age: " + age + "->>" + list));

    }

    public static void groupingByWithSet(List<Employee> employees) {
        // groupingBy + toSet()
    }

    public static void groupingByWithTreeMap(List<Employee> employees) {
        // groupingBy + TreeMap + toSet()

        Map<Integer, Set<Employee>> sortedByAge = employees.stream().collect(Collectors.groupingBy(e -> e.getAge(), TreeMap::new, Collectors.toSet()));
        sortedByAge.forEach((age, sortedEmployees) -> {
            System.out.println("Age:" + age + "->" + sortedEmployees);

        });

    }

    public static void groupingByWithMapping(List<Employee> employees) {
        // groupingBy + mapping()
        Map<Integer, Set<String>> groupByAge = employees.stream()
                .collect(Collectors.groupingBy(Employee::getAge, () -> new TreeMap<>(), Collectors.mapping(e -> e.getName(), Collectors.toSet())));
        System.out.println("GroupBy Age" + groupByAge);

    }

    static void main() {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Sachin", 2));
        employees.add(new Employee("Rahul", 1));
        employees.add(new Employee("Sachin", 2));
        employees.add(new Employee("Neha", 1));
        employees.add(new Employee("Pooja", 3));


        basicGroupingBy(employees);

        groupingByWithSet(employees);

        groupingByWithTreeMap(employees);

        groupingByWithMapping(employees);

    }
}
