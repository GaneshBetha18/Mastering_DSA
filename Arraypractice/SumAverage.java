package Arraypractice;

public class SumAverage {
    public static void main(String[] args) {

        //Find the sum of all elements in an array.
        // int[] arr = {10,20,30,40,50};
        // int sum = 0;

        // for(int i=0;i<arr.length;i++){
        //     sum += arr[i];
        //     }
        //     System.out.println("Sum:" + sum);


        //Calculate the average of elements in an array.
        int[] arr = {10,20,30,40,50};
        int sum = 0;

        for(int i=0;i<arr.length;i++){
            sum += arr[i];
            }
            double avg = (double)sum/arr.length;
            System.out.println("Sum:" + avg);
    }
}

