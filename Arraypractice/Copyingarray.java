package Arraypractice;

public class Copyingarray {
    public static void main(String[] args) {

        //Copy all elements of one array into another array.
        // int[] arr = {10,21,34,52,20,30};
        // int[] b = new int[arr.length];

        // for(int i=0;i<arr.length;i++){
        //     b[i] = arr[i];
        // }
        // System.out.print("Orginal array: ");
        // for(int i=0;i<arr.length;i++){
        //     System.out.print(arr[i] + " ");
        // }
        // System.out.println();
        // System.out.print("Reversed array: ");
        // for(int i=0;i<b.length;i++){
        //     System.out.print(b[i] + " ");
        // }

        //Copy only even elements from one array to another array.
        int[] arr = {10,21,30,25,62,42,50,21,13};
        int evencount = 0;
        
        for(int i=0;i<arr.length;i++){
            if(arr[i] % 2 == 0){
                evencount++;
            }
        }
        System.out.println("Even elements count: " + evencount);
        int[] b = new int[evencount];

        for(int i=0;i<b.length;i++){
            b[i] = arr[i];
        }
        System.out.print("Orginal array: ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        System.out.print("Even elements array: ");
        for(int i=0;i<b.length;i++){
            System.out.print(b[i] + " ");
        }
    }
}
