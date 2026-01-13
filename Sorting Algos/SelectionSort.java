//This is the one-&-only code for Selection Sort 
import java.util.*;
public class SelectionSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //inputting size and elements of the array 
        System.out.println("Enter the size of the array: ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter the elements: ");
        for(int i=0 ; i<size ; i++){
            arr[i] = sc.nextInt();
        }

        //Selection sorting Algorithm 
        for(int i=0 ; i<arr.length-1 ; i++){
            int smallest = i;
            for(int j=i+1 ; j<arr.length ; j++){
                if(arr[smallest] > arr[j]){
                    smallest = j;
                }
            }
            //Swapping 
            int temp = arr[smallest];
            arr[smallest] = arr[i];
            arr[i] = temp;
        }

        //Printing the sorted array 
        System.out.print("Sorted array: ");
        for(int i=0 ; i<size ; i++){
            System.out.print(arr[i] + " ");
        }
}
}
//Time complexity - O(n^2)
//Space complexity - O(1)