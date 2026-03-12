package Arrays;

public class Elementsfrequency {
    public static void main(String[] args){
        int[] arr = {10,20,30,10,20,30,10,40,50,20};

        int[] freq = new int[100];

        for(int i=0;i<arr.length;i++){
            freq[arr[i]]++;
        }
        for(int i=0;i<freq.length;i++){
            if(freq[i]>0){
                System.out.println(i + " -> " + freq[i]);
            }
        }
    }
}
