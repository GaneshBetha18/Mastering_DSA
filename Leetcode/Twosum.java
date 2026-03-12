package Leetcode;

public class Twosum {
    public static void main(String[] args) {
     
        //two sum
        int[] arr = {2,7,11,15,16};
        int target = 9;

        int[] result = twosum(arr, target);
        System.out.println("Two sum element indices: ");
        System.out.println(result[0] + " " + result[1]);
    }

    static int[] twosum(int[] arr, int target){
        int[] b = new int[2];
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(target == arr[i] + arr[j]){
                    b[0] = i;
                    b[1] = j;
                }
            }
        }
        return b;
    }
}
