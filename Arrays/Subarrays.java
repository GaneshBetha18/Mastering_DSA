package Arrays;

public class Subarrays {
    public static void main(String[] args){
    int[] arr = {1,2,3,4,5};
    printSubarrays(arr);
    }
    static void printSubarrays(int[] arr){
        int ts = 0;
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                for(int k=i;k<=j;k++){
                    System.out.print(arr[k] + " ");
                }
                System.out.println();
                ts++;
            }
        }
        System.out.println("Total subarrays: " + ts);
    }
}
