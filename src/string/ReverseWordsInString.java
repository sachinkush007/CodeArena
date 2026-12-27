package string;

public class ReverseWordsInString {

    public static void reverseStringUsingTwoPointer(String s){
        String[] words=s.split(" ");
        StringBuilder result=new StringBuilder();
        for(String word:words){
            int left=0;
            int right=word.length()-1;
            char[] ch=word.toCharArray();
            while (right>left){
                char temp=ch[right];
                ch[right]=ch[left];
                ch[left]=temp;

                right--;
                left++;

            }
            result.append(ch).append(" ");


        }
        System.out.print(result);
    }
    static void main() {
        String str="Java is awesome";
        String result="";

        String[] words=str.split(" ");
        for(String word:words){
            System.out.println(word.length());

            for(int i= word.length()-1;i>=0;i--){
                result=result+word.charAt(i);
            }
            result += " ";
        }
        System.out.println(result);
        reverseStringUsingTwoPointer(str);
    }
}
