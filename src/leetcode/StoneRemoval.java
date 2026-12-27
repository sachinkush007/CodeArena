package leetcode;

public class StoneRemoval {
    public static boolean canAliceWin(int n) {

        int rem=10;
        int move=1;
        while(n>rem){
            n=n-rem;
            // move=1-move;
            rem--;
        }
        return rem % 2 != 0;


    }

    static void main() {
        System.out.println(canAliceWin(10));
    }
}
