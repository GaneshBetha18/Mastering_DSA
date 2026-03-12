package Arraypractice;

public class ReverseanArray {
    public static void main(String[] args) {
        // int[] arr = {10,20,30,40,50,60};
        // System.out.print("Reversed array: ");

        // for(int i=arr.length-1;i>=0;i--){
        //     System.out.print(arr[i] + " ");
        // }

        //Reverse an array using another array.
    //     int[] arr = {10,20,30,40,50,60};
    //     reverseanarray(arr);
    //     System.out.print("Reversed array: ");

    //     for(int i=0;i<arr.length;i++){
    //         System.out.print(arr[i] + " ");
    //     }
    // }

    // static void reverseanarray(int[] arr){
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

        int[] arr = {10,20,30,40,50,60};
        int[] rev = new int[arr.length];

        for(int i=0;i<arr.length;i++){
            rev[i] = arr[arr.length - 1 - i];
        }
        System.out.println("original array: ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]  + " ");
        }
        System.out.println();
        System.out.println("Reversed array: ");
        for(int i=0;i<rev.length;i++){
            System.out.print(rev[i] + " ");
        }
    }
}
