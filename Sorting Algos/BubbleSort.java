//This is the optimised code for Bubble Sorting Algorithm
import java.util.*;
public class BubbleSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array: ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter the elements of the array: ");
        for(int i=0 ; i<size ; i++){
            arr[i] = sc.nextInt();
        }

        //Bubble-Sort Algorithm 
        for(int i=0 ; i<size-1 ; i++){
            Boolean swapped = false; //Optimization to check if array is already sorted
            for(int j=0 ; j<size-1-i ; j++){
                if(arr[j] > arr[j+1]){
                    //Swapping 
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swapped = true;
                }
            }

            //If no swaps happened , array is already sorted. 
            if(!swapped){
                break;
            }
        }
        //Printing the sorted array 
        System.out.println("Sorted Array: ");
        for(int i=0 ; i<arr.length ; i++){
            System.out.print(arr[i] + " ");
        }

    }
}
// Time Complexity - O(n^2)
// Space Complexity - O(1)