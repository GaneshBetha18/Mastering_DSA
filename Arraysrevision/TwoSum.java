package Arraysrevision;

public class TwoSum {

    public static int[] twosum(int[] arr, int target) {
        int[] b = new int[2];
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i] + arr[j] == target){
                    b[0] = i;
                    b[1] = j;
                }
            }
        }
        return b;
    }
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50,60};
        int target = 30;
        int[] result = twosum(arr, target);
        System.out.println(result[0] + " " + result[1]); 
    }
}
