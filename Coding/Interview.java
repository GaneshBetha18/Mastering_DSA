package Coding;
import java.util.Scanner;
public class Interview {
    public static void main(String[] args) {
        //Even or Odd
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter a number: ");
        // int n = sc.nextInt();

        // if(n % 2 == 0){
        //     System.out.println("even number");
        // } else {
        // System.out.println("even number");
        // }
        // sc.close();

        //Palindrome
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter a number: ");
        // int n = sc.nextInt();

        // int num = n;
        // int rev = 0;

        // if(n < 0){
        //     System.out.println("Not a palindrome");
        // }
        // while(n > 0){
        //     rev = rev * 10 + n % 10;
        //     n = n/10;
        // }

        // if(num == rev){
        //     System.out.println("Palindrome");
        // } else {
        //     System.out.println("not a palindrome");
        // }
        // sc.close();

        //Fibonacci Series
        // Scanner sc = new Scanner(System.in);

        // System.out.print("Enter how many terms: ");
        // int n = sc.nextInt();

        // int a = 0, b = 1;

        // System.out.print("Fibonacci Series: ");

        // for (int i = 1; i <= n; i++) {
        //     System.out.print(a + " ");

        //     int c = a + b;  // next number
        //     a = b;          // move b to a
        //     b = c;          // move c to b
        // }

        // sc.close();

        //Prime check
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter a number: ");
        // int n = sc.nextInt();

        // boolean isPrime = true;

        // if(n <= 1){
        //     isPrime = false;
        // } else {
        //     for(int i=2;i<n;i++){
        //         if(n % i == 0){
        //             isPrime = false;
        //             break;
        //         }
        //     }
        // }
        // if(isPrime){
        //     System.out.println("Prime Number");
        // } else {
        //     System.out.println("Not a prime");
        // }
        // sc.close();

        //ArmStrong number
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int num = n;
        int temp = n;
        int digits = 0;
        int sum = 0;

        // Count digits
        while (temp > 0) {
            digits++;
            temp = temp / 10;
        }
        temp = n; // reset temp
        // Calculate Armstrong sum
        while (temp > 0) {
            int d = temp % 10;
            sum = sum + (int) Math.pow(d, digits);
            temp = temp / 10;
        }

        if (sum == num) {
            System.out.println("Armstrong number");
        } else {
            System.out.println("Not an Armstrong number");
        }

        sc.close();
    }
}
