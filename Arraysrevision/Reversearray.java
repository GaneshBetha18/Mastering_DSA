package Arraysrevision;

public class Reversearray {
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50};
        
        // for(int i=arr.length-1;i>=0;i--){
        //     System.out.println(arr[i] + " ");
        // }

        int[] rev = new int[arr.length];
        for(int i=0;i<arr.length;i++){
            rev[i] = arr[arr.length-1-i];
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        for(int i=0;i<rev.length;i++){
            System.out.print(rev[i] + " ");
        }
    }
}
