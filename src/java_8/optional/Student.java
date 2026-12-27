package java_8.optional;

import java.util.Optional;

public class Student {
    static String getDefaultName(){
        return "sachin";
    }
    static void main() {

        String name = "sagk";


        Optional<String> result = Optional.ofNullable(name);

        System.out.println(result.orElse(getDefaultName()));
//        result.orElse("some");
    }

}
