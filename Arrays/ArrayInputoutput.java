package Arrays; // package declaration

import java.util.Scanner; // import scanner class 
public class ArrayInputoutput{ // class declaration
public static void main(String[] args) { // main method
    Scanner sc = new Scanner(System.in); // create scanner object
    System.out.print("Enter the size of array: ");     // prompt for size of array 
    int n = sc.nextInt(); // size of array
    
    int arr[] = new int[n]; // declare array
    System.out.print("Enter the elements of array:");  // prompt for input

    for(int i=0;i<n;i++){     // input elements
        arr[i]=sc.nextInt(); // read element
    }
    for(int i=0;i<n;i++){       // output elements
        System.out.print(arr[i]+ " "); // print element
        }
        System.out.println();       // new line
        System.out.print("Your array is:" + n);  // print size of array
    sc.close(); // close scanner
    }
}