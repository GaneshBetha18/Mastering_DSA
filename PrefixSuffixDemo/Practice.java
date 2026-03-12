package PrefixSuffixDemo;
// import java.util.*;
public class Practice {
    public static void main(String[] args) {
        
        //1️⃣ Build Prefix Array
        // int[] arr = {1,3,5,2,2};
        // int[] prefix = new int[arr.length];
        // prefix[0] = arr[0];
        // for(int i=1;i<arr.length;i++){
        //     prefix[i] = prefix[i-1] + arr[i];
        // }
        // for(int i=0;i<prefix.length;i++){
        //     System.out.print(prefix[i] + " ");    
        // }

        //2️⃣ Build Suffix Array
        // int[] arr = {1,3,5,2,2};
        // int[] suffix = new int[arr.length];
        // int n = arr.length;
        // suffix[n-1] = arr[n-1];

        // for(int i=n-2;i>=0;i--){
        //     suffix[i] = suffix[i+1] + arr[i];
        // }
        // for(int i=0;i<suffix.length;i++){
        //     System.out.print(suffix[i] + " ");
        // }

        //3️⃣ Range Sum Query (Single Query)
        // int[] arr = {2, 4, 6, 8, 10};
        // int L = 1;
        // int R = 3;

        // int[] prefix = new int[arr.length];
        // prefix[0] = arr[0];
        // for(int i=1;i<arr.length;i++){
        //     prefix[i] = prefix[i-1] + arr[i];
        // }
        // int sum = 0;
        // if(L == 0){
        //     sum = prefix[R];
        // } if(L > 0){
        //     sum = prefix[R] - prefix[L-1];
        // }
        // System.out.println("Range Sum : " + sum);

        // int[] arr = {5, 2, 7, 3, 6};
        // int n = arr.length;
        // int[] prefix = new int[n];

        // prefix[0] = arr[0];
        // for(int i=1;i<arr.length;i++){
        //     prefix[i] = prefix[i-1] + arr[i];
        // }
        // int totalsum = prefix[n-1];
        // System.out.println(totalsum);

        // 6️⃣ Equilibrium Index
        // int[] arr = {1,3,5,2,2};
        // int n = arr.length;

        // int[] prefix = new int[n];
        // int[] suffix = new int[n];

        // prefix[0] = arr[0];
        // suffix[n-1] = arr[n-1];

        // for(int i=1;i<n;i++){
        //     prefix[i] = prefix[i-1] + arr[i];
        // }
        // for(int i=n-2;i>=0;i--){
        //     suffix[i] = suffix[i+1] + arr[i];
        // }

        // int eqIndex = -1;
        // for(int i=0;i<n;i++){
        //     int leftsum = (i==0) ? 0 : prefix[i-1];
        //     int rightsum = (i==n-1) ? 0 : suffix[i+1];

        //     if(leftsum == rightsum){
        //         eqIndex = i;
        //         break;
                // System.out.println("Equilibrium index : " + i);
                // return;
        //     }
        // }
        // System.out.println("Not found Equilibrium index");

        // if(eqIndex != -1){
        //     System.out.println("Equilibrium index : " + eqIndex);
        // } else {
        //     System.out.println("Not found Equilibrium index");   
        // }


        //7️⃣ Partition Array Into Two Equal Sum Parts

        // int[] arr = {5, 2, 2, 9};
        // int totalsum = 0;

        // for(int i=0;i<arr.length;i++){
        //     totalsum += arr[i];
        // }
        
        // boolean canPartion= false;
        // if(totalsum % 2 != 0){
        //     canPartion= false;
        // } else {
        //     int prefix = 0;
        //     int target = totalsum/2;

        //     for(int i=0;i<arr.length;i++){
        //         prefix += arr[i];

        //         if(prefix == target){
        //             canPartion = true;
        //             break;
        //         }
        //     }
        // }
        // System.out.println(canPartion);

        //8️⃣ Count Subarrays with Sum = K
        // arr = [1,2,3], k = 3

        // int[] arr = {1,2,3};
        // int k = 3;
        // int count = 0;

        // for(int i=0;i<arr.length;i++){
        //     int sum = 0;
        //     for(int j=i;j<arr.length;j++){
        //         sum += arr[j];

        //         if(sum == k){
        //             count++;
        //         }
        //     }
        // }
        // System.out.println(count);

        // int[] arr = {1,2,3};
        // int k =3;
        // Map<Integer, Integer> map = new HashMap<>();
        // map.put(0,1);
        // int prefix = 0;
        // int count = 0;
        
        // for(int i=0;i<arr.length;i++){
        //     prefix += arr[i];

        //     if(map.containsKey(prefix - k)){
        //         count += map.get(prefix - k);
        //     }
        //     map.put(prefix, map.getOrDefault(prefix, 0) + 1);
        // }
        // System.out.println(count);

        //9️⃣ Maximum Prefix Sum

        // int[] arr = {1,2,3};
        // int max = Integer.MIN_VALUE;
        // int prefix = 0;
        // for(int i=0;i<arr.length;i++){
        //     prefix += arr[i];
        //     // max = Math.max(prefix, max);

        //     // if(prefix > max){
        //     //     max = prefix;
        //     // }
        // }
        // System.out.println(max);

        //🔟 Minimum Suffix Sum
        int[] arr = {1,2,3};
        int suffix = 0;
        int min = Integer.MAX_VALUE;

        for(int i=arr.length-1;i>=0;i--){
            suffix += arr[i];

            min = Math.min(min, suffix);
        }
        System.out.println(min);
    }
}
