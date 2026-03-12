package Arraysrevision;

public class ConsecutiveCountPrint {
    public static void main(String[] args) {
        //  int[] arr = {1, 1, 0, 0, 0, 1, 1, 1, 0, 1};
        //     int count = 1;
        //     for(int i=1;i<arr.length;i++){
        //         if(arr[i] == arr[i-1]){
        //             count++;
        //         } else {
        //             System.out.println(arr[i-1] + "->" + count + "times");
        //             count = 1;
        //         }
        //     }
        //     System.out.println(arr[arr.length -1] + "->" + count + "times");

        //✅ A) Count maximum consecutive 1s
        // int[] arr = {1, 1, 0, 0, 0, 1, 1, 1, 0, 1};
        // int max = 0;
        // int count = 0;
        // for(int n : arr){
        //     if(n == 1){
        //         count++;
        //     } else { 
        //         count = 0;
        //     }
        //     max = Math.max(max, count);
        // }
        // System.out.println(max);

        //✅ B) Count total consecutive groups
        int[] arr = {1, 1, 0, 0, 0, 1, 1, 1, 0, 1};

        int group = 1;

        for(int i=1;i<arr.length;i++){
            if(arr[i] != arr[i-1]){
                group++;
            } 
        }
        System.out.println(group);
    }
}
