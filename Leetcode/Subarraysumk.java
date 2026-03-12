package Leetcode;
import java.util.*;
public class Subarraysumk {
    public static void main(String[] args) {
        //Brute Force 
        // int[] arr = {9,4,20,3,10,5};
        // int tar = 33;

        // int count = 0;
        // for(int i=0;i<arr.length;i++){
        //     int sum = 0;
        //     for(int j=i;j<arr.length;j++){
        //         sum = sum + arr[j];
        //         if(sum == tar){
        //             count++;
        //         }
        //     }
        // }
        // System.out.println(count);

        //using HashMap + prefix sum
        int[] arr = {9,4,20,3,10,5};
        int tar = 33;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0,1);
        
        int Curprefixsum = 0;
        int count = 0;

        for(int i=0;i<arr.length;i++){
            Curprefixsum += arr[i];

            if(map.containsKey(Curprefixsum - tar)){
                count += map.get(Curprefixsum - tar);
            }
            map.put(Curprefixsum, map.getOrDefault(Curprefixsum, 0) + 1);
        }
        System.out.println(count);
    }  
}
