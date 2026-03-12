package Arraysrevision;

public class Maxmin {
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50};
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for(int i=0;i<arr.length;i++){
            max = Math.max(max, arr[i]);
            min = Math.min(min, arr[i]);
        }
        System.out.println(max);
        System.out.println(min);
    }  
}
