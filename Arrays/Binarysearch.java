package Arrays;

public class Binarysearch {
    public static void main(String[ ] args){
        int[] arr = {10,20,30,40,50};
        int target = 40;
        int index = binarysearch(arr, target); // Call binary search function

        if(index != -1){
            System.out.println("Element found at index: " + index);
        }else{
            System.out.println("Element not found");
        }
    }

        static int binarysearch(int[] arr,int target){
            int start = 0;
            int end = arr.length - 1;

            
            while(start<=end){
            int mid = start + (end - start) / 2;
            if(arr[mid] == target){
                return mid;
            }else if(arr[mid] < target){
                start = mid + 1;
            }else{
                end = mid - 1;
            }
        }
        return -1;
    }
}
