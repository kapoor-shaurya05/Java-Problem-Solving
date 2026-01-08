import java.util.*;
public class adding_digits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        int sum = 0;

        for(; num!=0 ; num/=10){
            int digit = num % 10;
            sum = sum + digit;
        }
        System.out.println("The sum of all the digits in your number is : " + sum);
    }
}