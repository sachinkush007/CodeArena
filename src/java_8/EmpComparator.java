package java_8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.TreeSet;

public class EmpComparator {

    static void main() {

      Comparator<Employee3>byName=(e1,e2)-> e1.name.compareTo(e2.name);
//        Comparator<Employee3>byName=Comparator.comparing(e->e.name);

//        Comparator<Employee3>byAge=(e1,e2)-> Integer.compare(e1.id,e2.id);
      Comparator<Employee3>byAge= Comparator.comparingInt(e -> e.id);




        TreeSet<Employee3> employees = new TreeSet<>(byName);

        employees.add(new Employee3(103, "Amit"));
        employees.add(new Employee3(101, "Sachin"));
        employees.add(new Employee3(102, "Rahul"));

        employees.forEach(System.out::println);

    }



}

//class Employee3 implements Comparable<Employee3>{
    class Employee3{

        int id;
    String name;

    Employee3(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return id + " " + name;
    }

//    @Override
//    public int compareTo(Employee3 e) {
//        return this.id-e.id;
//    }
}
