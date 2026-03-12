package Arraypractice;

public class Logicbuilding {
    public static void main(String[] args) {
        // int[] arr = {2,-4,9,6,-1,-6,-3,-4};
        
        // for(int i=0;i<arr.length;i++){
        //     if(arr[i] < 0){
        //         arr[i] = 0;
        //     }
        // }
        // System.out.print("Updated Array: ");
        // for(int i=0;i<arr.length;i++){
        //     System.out.print(arr[i] + " ");
        // }

        //Check whether an array is sorted in ascending order.
        int[] arr = {1,2,3,4,5};

        boolean isSorted = true;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i] > arr[i+1]){
                isSorted = false;
                break;
            }
        }
        if(isSorted){
            System.out.println("Sorted array");
        }else{
            System.out.println("unsorted array");
        }
    }
}
