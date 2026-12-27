package java_8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortEmpUsingComparator {

    public static void sortedByAgeInAscending(List<Employee> employee) {
        List<Employee> sortedInASC = employee.stream().sorted(Comparator.comparing(Employee::getAge))
                .collect(Collectors.toList());
        sortedInASC.forEach(System.out::println);

        for (Employee employee1 : sortedInASC) {
            System.out.println("Age-> " + employee1.getAge() + " : " + employee1.getName());
        }
    }

    public static void sortedByAgeInDescending(List<Employee> employee) {
        List<Employee> sortedInASC = employee.stream().sorted(Comparator.comparing((Employee e) -> e.getAge())
                .reversed()).collect(Collectors.toList());

        sortedInASC.forEach(e -> System.out.println(e.getAge() + " : " + e.getName()));
    }

    public static void sortByAgeThenName(List<Employee> employees) {
        List<Employee> sortByAgeThenName = employees.stream().sorted(Comparator.comparing(Employee::getAge).thenComparing(Employee::getName)).toList();

        sortByAgeThenName.forEach(e -> System.out.println(e.getAge() + " : " + e.getName()));
    }

    static void main() {

        List<Employee> employees = Arrays.asList(
                new Employee("Sachin", 2),
                new Employee("Rahul", 1),
                new Employee("Sachin", 2),
                new Employee("Neha", 1),
                new Employee("Pooja", 3)
        );

        sortedByAgeInAscending(employees);

        System.out.println("*********************************************************");
        sortedByAgeInDescending(employees);
        System.out.println("*********************************************************");
        sortByAgeThenName(employees);
    }
}
