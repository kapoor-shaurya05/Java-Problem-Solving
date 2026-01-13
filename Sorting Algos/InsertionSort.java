import java.util.*;
public class InsertionSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Taking input of size & elements of the array from user 
        System.out.println("Enter the size of the array: ");
        int size = sc.nextInt();

        int[] arr = new int[size];
        
        System.out.println("Enter the elements: ");
        for(int i=0 ; i<size ; i++){
            arr[i] = sc.nextInt();
        }

        //Insertion Sorting Algorithm 
        for(int i=1 ; i<arr.length ; i++){
            int curr = arr[i];
            int prev = i-1;
            //finding correct position to insert 
            while(prev >= 0 && arr[prev] > curr){
                arr[prev+1] = arr[prev];
                prev--;
            }
            //Insertion 
            arr[prev+1] = curr;
        }

        //Printing the sorted array 
        for(int i=0 ; i<size ; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
// Time Complexity - O(n^2)
// Space Complexity - O(1)