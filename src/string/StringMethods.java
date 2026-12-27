package string;

public class StringMethods {
    static void main() {
        String s1="Sachin";
        String s2=new String("Sachin");
        String s3=s2.intern();

        System.out.println(s1.equals(s2));
        System.out.println(s1==s2);
        System.out.println(s1==s3);
    }
}
