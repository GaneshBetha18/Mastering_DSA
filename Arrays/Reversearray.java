package Arrays;

public class Reversearray {
    public static void main(String[] args){
        int[] arr = {10,20,30,40,50};
        System.out.println("reverse array: ");

        for(int i=arr.length-1;i >=0; i--){
            System.out.print(arr[i] + " ");
        }
    }
    // public static void main(String[] args){
    //     int[] arr = {10,20,30,40,50};
        
    //     reverseArray(arr);
    //     System.out.print("Reversed array: ");

    //     for(int num : arr){
    //         System.out.print(num + " ");
    //     }
    // }

    // static void reverseArray(int[] arr){
    //     int n = arr.length;
    //     int start = 0;
    //     int end = n-1;

    //     while(start < end){
    //         int temp = arr[start];
    //         arr[start] = arr[end];
    //         arr[end] = temp;

    //         start++;
    //         end--;
    //     }
    // }
}
