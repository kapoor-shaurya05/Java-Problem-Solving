import java.util.Scanner;

public class CbsePercentageCalculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the total number of marks in all subjects : ");
        float total = sc.nextInt();
        System.out.print("Enter marks in English : ");
        float english = sc.nextFloat();
        System.out.print("Enter marks in Maths : ");
        float maths = sc.nextFloat();
        System.out.print("Enter marks in Physics : ");
        float physics = sc.nextFloat();
        System.out.print("Enter marks in Chemistry : ");
        float chemistry = sc.nextFloat();
        System.out.print("Enter marks in GK : ");
        float gk = sc.nextFloat();

        float average = ( english + maths + physics + chemistry + gk )/total ;
        float percentage = average * 100 ;
        System.out.print(percentage+" %");
}
}