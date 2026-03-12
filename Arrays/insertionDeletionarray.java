package Arrays;

public class insertionDeletionarray {
    public static void main(String[] args) {
        int arr[] = {10,20,30,40};
        int n = 4;
        int index = 2;
        // int value = 25;

        // for(int i = n-1;i>index;i--){
        //     arr[i] = arr[i-1];
        // }
        // arr[index] = value;

        for(int i=index;i<n-1;i++){
            arr[i] = arr[i+1];
        }
        n--;

        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
    }
}
