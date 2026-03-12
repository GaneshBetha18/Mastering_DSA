package Arraysrevision;
public class Basicoperations {
    public static void main(String[] args) {
    //updation
    //     int[] arr = {10,20,30,40,50};
    //     arr[2] = 99;

    //     for(int i=0;i<arr.length;i++){
    //     System.out.println(arr[i] + " ");
    // }

    //Deletion
    // int[] arr = {10,20,30,40,50};
    // int pos = 1;
    //     for(int i=pos;i<arr.length-1;i++){
    //         arr[i] = arr[i+1]; 
    //     }
    //     arr[arr.length-1] = 0;
    //     for(int i=0;i<arr.length;i++){
    //         System.out.println(arr[i]);
    //     }

    //insertion
    // int[] arr = {10,20,30,40,50};
    // int pos = 2;
    // int val = 28;
    //     for(int i=arr.length-1;i>pos;i--){
    //         arr[i] = arr[i-1];
    //     }
    //     arr[pos] = val;
    //     for(int i=0;i<arr.length;i++){
    //         System.out.println(arr[i] + " ");
    //     }

    //Linear Search
    int[] arr = {10,20,30,40,50};
    int tar = 30;
    boolean found = false;

        for(int i=0;i<arr.length;i++){
            if(arr[i] == tar){
                System.out.println("Found At :" + i);
                found = true;
                break;
            }
        }
        if(!found){
            System.out.println("Not Found");
        }
    }
}
