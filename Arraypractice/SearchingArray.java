package Arraypractice;

public class SearchingArray {
    public static void main(String[] args){
        //Search for a given element in an array using linear search and print its index.
        // int[] arr = {10,20,30,40,50,60};
        // int key = 60;
        // int index = -1;

        // for(int i=0;i<arr.length;i++){
        //   if(arr[i] == key){
        //     index = i;
        //     break;
        //   }
        // }
        // if(index != -1){
        //     System.out.println("Element index found at: " + index);
        // } else {
        //     System.out.println("Element not found");
        // }
        // int index = SearchingArray(arr, key);

        // if(index != -1){
        //     System.out.println("Element found at index: " + index);
        // }else{
        //     System.out.println("Element not found");
        // }
        // }
        // static int SearchingArray(int[] arr, int key){
        //     for(int i=0;i<arr.length;i++){
        //         if(arr[i] == key){
        //             return i;
        //         }
        //     }
        //     return -1;

        //Count how many times a given element appears in an array.

        int[] arr = {10,20,30,40,50,60};
        int count = 0;
        int target = 30;
        System.out.println("element appears in an array: ");

        for(int i=0;i<arr.length;i++){
            if(arr[i] == target){
                count++;
            }
        }
        System.out.println(count);
    }
}
