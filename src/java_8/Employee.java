package java_8;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Employee {

    String name;
    int age;

    public Employee(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return age == employee.age && Objects.equals(name, employee.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }


    static void main() {
        Employee employee1=new Employee("A", 18);
        Employee employee2 =new Employee("B", 12);

        System.out.println(employee1.hashCode());
        System.out.println(employee2.hashCode());

        System.out.println(employee1.equals(employee2));


        Map<Employee, String> map = new HashMap<>();

        map.put(employee1, "Sachin");

        System.out.println(map.get(employee2));

    }

}
