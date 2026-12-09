/*
Remember Selection Sort in 3 steps:
1. Find the smallest element.
2. Swap it with the current element.
3. Repeat until the array is sorted.
 */

package dsa.Sorting;

public class SelectionSort {

    public static void selectionSort(int[] arr){
        int n = arr.length;

        for(int i=0; i<n-1; i++){
            int minIndex = i;
            for(int j=i+1; j<n; j++){
                if(arr[j]<arr[minIndex]){
                    minIndex = j;
                }
            }

            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }

    }


    public static void main(String[] args) {
        int[] arr = {10,8,5,7,20,4,90};

        selectionSort(arr);

        for(int n: arr){
            System.out.print(n+" ");
        }
    }
}
