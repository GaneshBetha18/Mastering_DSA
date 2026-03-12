package Arrays;

public class Basicoperations {
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5};
        // int n = 5;
        // int index = 3;
        // int value = 10;
        
        //Insertion operation
        // for(int i=n-1;i>index;i--){
        //     arr[i] = arr[i-1];
        // }
        // arr[index] = value;
        // basicoperations(arr, n);
    // }
        // Deletion operation
        // for(int i=index;i<n-1;i++){
        //     arr[i] = arr[i+1];
        // }
        // n--;
    //     basicoperations(arr, n);
    // }

    //Update operation
    arr[1] = 20;
    basicoperations(arr, arr.length); //print updated array
    }
    static void basicoperations(int[] arr, int n){
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
    }
}
