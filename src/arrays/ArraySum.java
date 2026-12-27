package arrays;

import java.util.Arrays;

public class ArraySum {
    static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int k = 3;

        int[] result = new int[arr.length];

//        int start=0;
        for(int i=0;i< arr.length;i++){
            int sum=0;
            int start;
            if(i<k){
                start=0;
            }
            else {
                start=i-k+1;
                System.out.println(start);
            }
            for (int j=start;j<=i;j++){
                sum+=arr[j];
                result[i]=sum;
            }
            result[i]=sum;
            System.out.println(Arrays.toString(result));

        }

        System.out.println(Arrays.toString(result));
    }
}
