package string;

import java.util.HashMap;

public class CharacterFrequencyChecker {

    public static boolean checkCharacters(String s1, String s2) {

        HashMap<Character, Integer> map = new HashMap<>();

        for(Character ch:s2.toCharArray()){
            if(!map.containsKey(ch)){
                map.put(ch,1);
            }
            else {
                map.put(ch,map.get(ch)+1);
            }
        }
        System.out.println(map);

        for(Character ch:s1.toCharArray()){
            if(!map.containsKey(ch)){
                return false;
            }
            int count=map.get(ch);
            if(count==0){
                return false;
            }
            map.put(ch,map.get(ch)-1);
        }
        return true;
    }
        static void main() {
        String s1 = "Sacchin";
        String s2 = "Sachiner";


            System.out.println(checkCharacters(s1,s2));

    }
}
