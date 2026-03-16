package ArrayAssignment;
import java.util.*;
public class BasicDemo {
    //1️⃣ Find Smallest Number in an Array
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     int n = sc.nextInt();
    //     int[] arr = new int[n];
    //     for(int i=0;i<n;i++){
    //         arr[i] = sc.nextInt();
    //     }
    //     int min = arr[0];
    //     for(int i=0;i<arr.length;i++){
    //         if(arr[i] < min){
    //             min = arr[i];
    //         }
    //     }
    //     System.out.println(min);
    //     sc.close();
    //}

    //2️⃣ Find Largest Number
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     int n = sc.nextInt();
    //     int[] arr = new int[n];

    //     for(int i=0;i<n;i++){
    //         arr[i] = sc.nextInt();
    //     }
    //     int max = Integer.MIN_VALUE;
    //     for(int i=0;i<arr.length;i++){
    //         max = Math.max(max, arr[i]);
    //     }
    //     System.out.println(max);
    //     sc.close();
    // }

    //3️⃣ Second Smallest & Second Largest
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     int n = sc.nextInt();
    //     int[] arr = new int[n];

    //     for(int i=0;i<n;i++){
    //         arr[i] = sc.nextInt();
    //     }
    //     int firstlargest = Integer.MIN_VALUE; 
    //     int Secondlargest = Integer.MIN_VALUE;
        
    //     for(int i=0;i<arr.length;i++){
    //         if(arr[i] > firstlargest){
    //             Secondlargest = firstlargest;
    //             firstlargest = arr[i];
    //         } else if(arr[i] > Secondlargest && arr[i] != firstlargest){
    //             Secondlargest = arr[i];
    //         }
    //     }
    //     System.out.println(Secondlargest);
    //     sc.close();
    // }

    //4️⃣ Reverse an Array
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     int n = sc.nextInt();
    //     int[] arr = new int[n];

    //     for(int i=0;i<n;i++){
    //         arr[i] = sc.nextInt();
    //     }
    //     for(int i=arr.length-1;i>=0;i--){
    //         System.err.print(arr[i] + " ");
    //     }
    //     sc.close();
    // }

    //5️⃣ Frequency of Each Element
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     int n = sc.nextInt();
    //     int[] arr = new int[n];

    //     for(int i=0;i<n;i++){
    //         arr[i] = sc.nextInt();
    //     }
    //     Arrays.sort(arr);
    //     int count = 1;
    //     for(int i=1;i<arr.length;i++){
    //         if(arr[i] == arr[i-1]){
    //             count++;
    //         } else {
    //             System.err.println(arr[i-1] + " " + count);
    //             count = 1;
    //         }
    //     }
    //     System.err.println(arr[n-1] + " " + count);
    //     sc.close();
    // }

    //6️⃣ Rearrange Increasing-Decreasing
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        System.err.println("Rearrange Increasing-Decreasing: ");
        for(int i=0;i<arr.length/2;i++){
            System.err.println(arr[i] + " ");
        }

        for(int i=arr.length-1;i>=arr.length/2;i--){
            System.err.println(arr[i] + " ");
        }
        sc.close();
    }
}
