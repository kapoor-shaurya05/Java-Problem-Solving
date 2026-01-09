import java.util.*;

public class Printing_interest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the principle amount : ");
        int p = sc.nextInt();
        System.out.print("Enter the rate of interest (in %p.a.) : ");
        int r = sc.nextInt();
        System.out.print("Enter the time period (in years) : ");
        float t = sc.nextFloat();

        Float SI = (p * r * t)/100;
        System.out.println("Simple Interest is: " + SI);

        double CI = p * Math.pow(1 + (r / 100), t) - p;
        System.out.println("Compound Interest is: " + CI);
    }
}