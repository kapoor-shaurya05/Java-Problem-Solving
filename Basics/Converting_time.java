import java.util.*;

public class Converting_time {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the number of seconds : ");
    long tot_sec = sc.nextLong();

    long hrs = tot_sec / 3600;
    long mins = (tot_sec %  3600) / 60;
    long secs = tot_sec % 60;

    System.out.println("Hours : " + hrs);
    System.out.println("Minutes : " + mins);
    System.out.println("Seconds : " + secs);
}
}