package Arraypractice;

public class Minimum {
    public static void main(String[] args) {

        //Find the smallest element in an array.
        // int[] arr = {20,2,50,15,30,74};
        // int smallest = Integer.MAX_VALUE;

        // for(int i=0;i<arr.length;i++){
        //     if(arr[i] < smallest){
        //         smallest = arr[i];
        //     }
        // }
        // System.out.print("Smallest Element: " + smallest);


        //Second smallest element in an array
        int[] arr = {20,2,50,15,30,74};
        int smallest = Integer.MAX_VALUE;
        int secondsmallest = Integer.MAX_VALUE;

        for(int i=0;i<arr.length;i++){
            if(arr[i] < smallest){
                secondsmallest = smallest;
                smallest = arr[i];
            } else if (arr[i] < secondsmallest && arr[i] != smallest){
                secondsmallest = arr[i];
            }
        }
        System.out.println("Smallest element: " + smallest);
        System.out.println("Secondsmallest element: " + secondsmallest);
    }
}
