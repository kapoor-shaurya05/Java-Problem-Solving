import java.util.*;

public class factorial_check {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number you want to find factorial of : ");
        int num = sc.nextInt();

        long fact = 1;

        for(int i = 1; i <= num ; i++){
            fact = fact * i;
        }
        System.out.println("The factorial of " + num + " is : " + fact);
    }
}