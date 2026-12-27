package arrays;

public class FindSubstring {

    public static int findSubString(String str1, String str2) {
        if (str2.length() > str1.length()) {
            return -1;
        }

        for (int i = 0; i <= str1.length() - str2.length(); i++) {
            boolean match = true;
            for (int j = 0; j < str2.length(); j++) {
                if (str1.charAt(i + j) != str2.charAt(j)) {
                    match = false;
                    break;
                }
            }
            if (match) {
                return i;
            }
        }
        return -1;
    }


    static void main() {
        System.out.println(findSubString("sadbutsad", "sad"));
    }
}
