import java.util.Scanner;

public class Temperature_converter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the temperature in Celcius : ");
        float cel = sc.nextFloat();

        float fah = (cel * (9/5.0f)) + 32.0f;
        System.out.println("the temperature in fahrenheit is : " + fah);

        float kel = cel + 273.15f;
        System.out.println("the temperature in kalvin is : " + kel);
    }
}