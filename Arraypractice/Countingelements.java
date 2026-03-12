package Arraypractice;

public class Countingelements {
    public static void main(String[] args) {

        //Count the number of positive, negative, and zero elements in an array.
        // int[] arr = {10,-20,0,30,-40,0,50,0,-60,0};
        // int poscount = 0;
        // int negcount = 0;
        // int zero = 0;

        // for(int i=0;i<arr.length;i++){
        //     if(arr[i] > 0){
        //         poscount++;
        //     } else if (arr[i] < 0){
        //         negcount++;
        //     } else {
        //         zero++;
        //     }
        // }
        // System.out.println("Positive elements count: " + poscount);
        // System.out.println("Negative elements count: " + negcount);
        // System.out.println("Zero elements count: " + zero);

        //Count how many elements are greater than a given number.
        int[] arr = {10,11,12,13,14,15,16,17};
        int number = 12;
        int count = 0;

        for(int i=0;i<arr.length;i++){
            if(arr[i] > number){
                count++;
            }
        }
        System.out.println("No.of.greater elements count: " + count);
    }
}
