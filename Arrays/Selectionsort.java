package Arrays;

public class Selectionsort {
    public static void main(String[] args){
        int arr[] = {64,25,12,22,11};
        
        selectionSort(arr); //call selection sort
        System.out.println("Sorted array:"); //print sorted array

        for(int i = 0; i < arr.length; i++){ //print sorted array
            System.out.print(arr[i] + " ");
        }
    }
        static void selectionSort(int[] arr){
            for(int i=0;i<arr.length-1;i++){
                int minPos = i;
                for(int j=i+1;j<arr.length;j++){
                    if(arr[minPos]>arr[j]){
                        minPos = j;
                    }
                }
                int temp = arr[i];
                arr[i] = arr[minPos];
                arr[minPos] = temp;
            }
        }
    }
