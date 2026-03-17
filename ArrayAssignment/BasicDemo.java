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
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     int n = sc.nextInt();
    //     int[] arr = new int[n];

    //     for(int i=0;i<n;i++){
    //         arr[i] = sc.nextInt();
    //     }
    //     Arrays.sort(arr);
    //     System.err.println("Rearrange Increasing-Decreasing: ");
    //     for(int i=0;i<arr.length/2;i++){
    //         System.err.println(arr[i] + " ");
    //     }

    //     for(int i=arr.length-1;i>=arr.length/2;i--){
    //         System.err.println(arr[i] + " ");
    //     }
    //     sc.close();
    // }

    //7️⃣ Sum of Array
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     int n = sc.nextInt();
    //     int[] arr = new int[n];

    //     for(int i=0;i<n;i++){
    //         arr[i] = sc.nextInt();
    //     }

    //     int sum = 0;
    //     for(int i=0;i<n;i++){
    //         sum += arr[i];
    //     }
    //     System.err.println(sum);
    //     sc.close();
    // }

    //8️⃣ Rotate Array by K
    // public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        // int[] arr = new int[n];
        // int k = sc.nextInt();

        // for(int i=0;i<n;i++){
        //     arr[i] = sc.nextInt();
        // }
    //     for(int i=k;i<n;i++){
    //         System.out.print(arr[i] + " ");
    //     }

    //     for(int i=0;i<k;i++){
    //         System.out.print(arr[i] + " ");
    //     }
    //     sc.close();
    // }

    //🔟 Median of Array
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        if(n%2 == 0){
            System.out.println((arr[n/2]+arr[n/2-1])/2.0);
        } else {
            System.out.println(arr[n/2]);
        }
        sc.close();
    }
}
