package Arrays;

public class Insertionsort {
    public static void main(String[] args){
        int[] arr = {12,20,10,30,50,25};
        insertionSort(arr); // call insertion sort method
        System.out.print("Sorted array:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
    }

    static void insertionSort(int[] arr){
        int n = arr.length;

        // Traverse through 1 to n
        for(int i=1;i<n;i++){
            int key = arr[i];
            int prev = i-1;
        // Move elements of arr[0..i-1], that are greater than key,
        // to one position ahead of their current position
            while(prev >= 0 && arr[prev] > key){
                arr[prev+1] = arr[prev];
                prev--; // decrement previous index
            }
            // Place key at after the element just smaller than it.
            arr[prev+1] = key;
        }
    }
}
