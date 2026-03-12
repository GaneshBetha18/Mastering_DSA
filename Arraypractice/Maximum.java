package Arraypractice;

public class Maximum {
    public static void main(String[] args) {

        //Find the largest element in an array.
        // int[] arr = {10,20,30,40,50,60};
        // int max = arr[0];
        // System.out.print("Largest element in array: ");

        // for(int i=0;i<arr.length;i++){
        //     if(arr[i] > max){
        //         max = arr[i];
        //     }
        // }
        // System.out.println(max);

        //Find the second largest element in an array (without sorting).
        int[] arr = {10,20,30,40,50,60};
        int largest = Integer.MIN_VALUE;
        int secondlargest = Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++){
            if(arr[i] > largest){
                secondlargest = largest;
                largest = arr[i];
            } else if(arr[i] > secondlargest && arr[i] != largest){
                secondlargest = arr[i];
            }
        }
        System.out.println("Largest element: " + largest);
        System.out.println("Second largest element: " + secondlargest);
    }
}
