package Arraypractice;

public class Bubblesort {
    public static void main(String[] args) {
    //Sorting an Array (Bubble Sort) (Ascending order)
    //     int[] arr = {12,50,20,42,63,2};

    //     bubbleSort(arr);
    //     System.out.println("Sorted array: ");

    //     for(int i=0;i<arr.length;i++){
    //         System.out.print(arr[i] + " ");
    //     }
    // }
    // static void bubbleSort(int[] arr){
    // for(int i=0;i<arr.length-1;i++){
    //     for(int j=0;j<arr.length-1-i;j++){
    //         if(arr[j] > arr[j+1]){
    //             int temp = arr[j];
    //             arr[j] = arr[j+1];
    //             arr[j+1] = temp;
    //             }
    //         }
    //     }


    //Sort an array in decending order using Bubble Sort.

    int[] arr = {12,50,20,42,63,2};

        bubbleSort(arr);
        System.out.println("Sorted array: ");

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
    }
    static void bubbleSort(int[] arr){
    for(int i=0;i<arr.length-1;i++){
        for(int j=0;j<arr.length-1-i;j++){
            if(arr[j] < arr[j+1]){
                int temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;
                }
            }
        }
    }
}
