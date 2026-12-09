package dsa.Sorting;

public class BubbleSort {


//    Bubble sort
    public static void bubbleSort(int[] arr){
        int n = arr.length;

        for(int i=0; i<n-1; i++){
            boolean swapped = false;
            for(int j=0; j<n-1-i; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swapped = true;
                }
            }

            if(!swapped){
                break;
            }

        }
    }


    public static void main(String[] args) {
        int[] arr = {10,8,5,7,20,4,90};

        bubbleSort(arr);

        for(int n: arr){
            System.out.print(n+" ");
        }
    }


}
