package Arraysrevision;

public class PrefixSum {
    public static void main(String[] args) {
        //int[] arr = {10,20,30,40,50};
        // int[] prefix = new int[arr.length];
        // prefix[0] = arr[0];

        // for(int i=1;i<arr.length;i++){
        //     prefix[i] = prefix[i-1] + arr[i];
        // }
        // for(int i=0;i<prefix.length;i++){
        //     System.out.println(prefix[i] + " ");
        // }


        //Java Syntax (Suffix Sum)
        //int[] arr = {10,20,30,40,50};
        // int[] suffix = new int[arr.length];
        // int n =arr.length;
        // suffix[n-1] = arr[n-1];
        // for(int i=n-2;i>=0;i--){
        //     suffix[i] = suffix[i+1] + arr[i];
        // }
        // for(int i=0;i<suffix.length;i++){
        //     System.out.print(suffix[i]+ " ");
        // }

        //Practice 
        //Q1. Find sum of range [L, R] using Prefix Sum , Range L=1, R=3

        // int[] arr = {10,20,30,40,50};
        // int n = arr.length;
        // int[] prefix = new int[n];
        
        // prefix[0] = arr[0];
        // for(int i=1;i<n;i++){
        //     prefix[i] = prefix[i-1] + arr[i];
        // }
        // int L = 1, R =3;
        // int sum;
        // if(L == 0){
        //     sum = prefix[R];
        // } else {
        //     sum = prefix[R] - prefix[L-1];
        // }
        // System.out.println(sum);

        //Q2. Find index where left sum = right sum (Equilibrium index)
        // int[] arr = {10,20,30,40,50};

    }
}
