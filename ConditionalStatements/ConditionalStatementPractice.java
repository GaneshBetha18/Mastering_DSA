package ConditionalStatements;

import java.util.Scanner;

public class ConditionalStatementPractice {
    public static void main(String[] args) {

        //1.Positive or Negative
        /** Scanner Sc =  new Scanner(System.in);
        System.out.print("Eneter Number: ");
        int num = Sc.nextInt();

        if(num > 0){
            System.out.println("The number is positive");
        }else if(num < 0){
            System.out.println("The number is Negative");
        }else{
            System.out.println("The number is Zero");
        }
        Sc.close(); **/

        //2 Even or Odd
        /** Scanner Sc = new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int num = Sc.nextInt();

        if(num % 2 == 0){
            System.out.println("The number is Even");
        } else {
            System.out.println("The number is odd");
        }
        Sc.close(); **/

        // 3. Greater of Two Numbers
        /** Scanner Sc = new Scanner(System.in);
        System.out.print("Enter a number1: ");
        int a = Sc.nextInt();

        System.out.print("Enter a number2: ");
        int b = Sc.nextInt();

        if(a > b){
            System.out.print("A is greater");
        } else if(b > a){
            System.out.print("B is greater");
        } else {
            System.out.print("Both are equal");
        }
        Sc.close(); **/

        //4. Equal or Not
        /** Scanner Sc = new Scanner(System.in);
        System.out.print("Enter a number1: ");
        int number1 = Sc.nextInt();

        System.out.print("Enter a number2: ");
        int number2 = Sc.nextInt();

        if(number1 == number2){
            System.out.println("Both numbers are equal");
        } else {
            System.out.println("Both numbers are not equal");
        }
        Sc.close(); **/

        //5. Voting Eligibility
        /** Scanner Sc = new Scanner(System.in);
        System.out.println("Enter age: ");
        int age = Sc.nextInt();

        if(age > 18){
            System.out.println("Eligibility for voting");
        }else {
            System.out.println("Not eligibility for voting");
        }
        Sc.close(); **/

        //6.Pass or Fail
        /** Scanner Sc = new Scanner(System.in);
        System.out.println("Enter Marks: ");
        int marks = Sc.nextInt();
        
        if(marks >= 40){
            System.out.println("Pass");
        }else{
            System.out.println("Fail");
        }
        Sc.close(); **/

        //7. Divisible by 5
        /** Scanner Sc = new Scanner(System.in);
        System.out.println("Enter number: ");
        int num = Sc.nextInt();

        if(num % 5 == 0){
            System.out.println("Divisible of 5");
        } else {
            System.out.println("not divisible of 5");
        }
        Sc.close(); **/

        // 8. Largest of Three Numbers
        /** Scanner Sc = new Scanner(System.in);
        System.out.print("Enter Value1: ");
        int a = Sc.nextInt();

        System.out.print("Enter Value2: ");
        int b = Sc.nextInt();

        System.out.print("Enter Value3: ");
        int c = Sc.nextInt();

        if(a>b && a>c){
            System.out.println("A is greater");
        } else if(b>c){
            System.out.println("B is greater");
        } else {
            System.out.println("C is greater");
        }
        Sc.close(); **/

        //9.Check Zero
        /** Scanner Sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int num = Sc.nextInt();

        if(num == 0){
            System.out.println("Number is Zero");
        } else if(num > 0){
            System.out.println("Number is Positive");
        } else {
            System.out.println("Number is negative");
        }
        Sc.close(); **/

        //10.Leap Year Check (Simple)
        /** Scanner Sc = new Scanner(System.in);
        System.out.println("Enter a year: ");
        int a = Sc.nextInt();

        if(a % 4 == 0){
            System.out.println("a is leap year");
        } else {
            System.out.println("a is not a leap year");
        }
        Sc.close(); **/

        //11. Print Numbers from 1 to 10
        /** for(int i=1;i<=10;i++){
            System.out.println(i);
        } **/

        /** Scanner Sc = new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int n = Sc.nextInt();

        for(int i=1;i<=n;i++){
            System.out.print(i + " ");
        }
        Sc.close(); **/

        // 12. Print Numbers from 10 to 1
        /** for(int i=10;i>=1;i--){
            System.out.println(i);
        } **/

        /** Scanner Sc = new Scanner(System.in);
        System.out.println("Enter number: ");
        int n = Sc.nextInt();

        for(int i=n;i>=1;i--){
            System.out.print(i + " ");
        }
        Sc.close(); **/

        //13.Sum of First N Numbers

        /** int sum = 0;
        for(int i=0;i<=10;i++){
            sum= sum+i;
        }
        System.out.println("Total Sum : " + sum ); **/

        /** Scanner Sc = new Scanner(System.in);
        System.out.print("Enter n value: ");
        int n = Sc.nextInt();
        int sum = 0;

        for(int i=1;i<=n;i++){
            sum = sum+i;
        }
        System.out.println("Total Sum: " + sum);
        Sc.close(); **/

        //14.Print Even Numbers (1–50)
        /** Scanner Sc = new Scanner(System.in);
        System.out.print("Enter value: ");
        int n = Sc.nextInt();

        for(int i=1;i<=n;i++){
            if(i % 2 == 0){
                System.out.print(i + " ");
            }
            Sc.close(); 
        } **/

        // 15. Count from 1 to N

        Scanner Sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = Sc.nextInt();

        int i = 1;
        int count = 0;
        while(i <= n){
            count++;
            System.out.println(i);
            i++;
        }
        System.out.println("Total count: " + count);
        Sc.close();

        //16. Multiplication Table
        /** Scanner Sc = new Scanner(System.in);
        System.out.println("Enter number: ");
        int n =  Sc.nextInt();

        // for(int i=1;i<=10;i++){
        //     System.out.println(n  + "x" + i + "=" + (n*i));

        int i = 1;
        while(i<=n){
            System.out.println(n  + "x" + i + "=" + (n*i));
            i++;
        }
        Sc.close(); **/

        /** Scanner Sc = new Scanner(System.in);
        System.out.println("Enter number: ");
        int n = Sc.nextInt();

        int count = 0; **/
        // while(n > 0){
        //     count++;
        //     n = n /10;
        //}

        /** for(; n>0;n = n/10){
            count++;
        }
        System.out.println(count);
        Sc.close(); **/

        //18. Sum of Digits
        // Scanner Sc = new Scanner(System.in);
        // int n = Sc.nextInt();

        // int sum = 0;
        // for(; n > 0;){
        //     sum = sum + (n % 10);
        //     n = n/10;
        // }
        // System.out.println(sum);
        // Sc.close();

        // int sum = 0;
        // while(n > 0){
        //     int digit = n % 10;
        //     sum = sum + digit;
        //     n = n / 10;
        // }
        // System.out.println("Digits sum: " + sum);
        // Sc.close();

        //19. Print Odd Numbers (1–100)
        // Scanner Sc = new Scanner(System.in);
        // System.out.println("Enter number: ");
        // int n = Sc.nextInt();

        // for(int i=1;i<n;i++){
        //     if(i % 2 != 0){
        //         System.out.print(i + " ");
        //     }
        //     Sc.close();
        // }

        //20.Factorial of a Number
        /** Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int fact = 1;

        for(int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        System.out.println("Factorial = " + fact);
        sc.close(); **/

        //21.Sum of 1 to 20 even numbers
        // int evensum = 0;
        // for(int i=1;i<=20;i++){
        //     if(i % 2 == 0){
        //         evensum = evensum + i;
        //     }
        // }
        // System.out.println("Evensum total: " + evensum);

        //22.Even and Odd sum
        // int num = 123456789;
        // int evensum = 0;
        // int oddsum = 0;
        // int evencount = 0;
        // int oddcount = 0;
        
        // while(num > 0){
        //     int lastdigit = num % 10;
        //     if(lastdigit % 2 == 0){
        //     evensum = evensum + lastdigit;
        //     evencount++;
        //     } else {
        //         oddsum = oddsum + lastdigit;
        //         oddcount++;
        //     }
        //     num = num /10;
        // }   
        // System.out.println("Oddsum total: " + oddsum);
        // System.out.println("Oddsum average: " + oddsum/oddcount);
        // System.out.println("Evensum total : " + evensum);
        // System.out.println("Evensum average : " + evensum/evencount);

        // int num = 00000;
        // int maxdigit = 0;

        // while(num > 0){
        //     int lastdigit = num % 10;
        //     if(lastdigit > maxdigit){
        //         maxdigit = lastdigit;
        //     }
        //     num = num / 10;
        // }
        // System.out.println("maximum digit: " + maxdigit);



        


    }
}

