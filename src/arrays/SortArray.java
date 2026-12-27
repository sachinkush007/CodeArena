package arrays;

import java.util.Arrays;

public class SortArray {

    //Exchange Sort
    public static void exchangeSort(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[j];
                    arr[j] = arr[i];
                    arr[i] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));

    }

    //Bubble Sort
    public static void bubbleSort(int [] arr){
        System.out.println(Arrays.toString(arr));
        for(int i=0;i<arr.length-1;i++){
            for (int j=0;j<arr.length-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }

//    public static void
    static void main() {

        int[] exchangeArr = {2, 4, 5, 1, 6, 3};

        int[] bubbleArr={2,0,2,1,1,0};
        exchangeSort(exchangeArr);
        System.out.println("* Using Bubble Sort *");
        bubbleSort(bubbleArr);

    }
}
