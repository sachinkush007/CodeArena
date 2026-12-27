package arrays;

public class FindMissingNumber {
    static void main() {
        int []arr={1,2,3,4,6};

        int num=arr.length+1;

        int arraySum=num*(num+1)/2;
        System.out.println(arraySum);

        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
        int missingNum=arraySum-sum;
        System.out.println(missingNum);
    }

}
