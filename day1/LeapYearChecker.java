package day1;
import java.util.Scanner;
public class LeapYearChecker {
    public static void main(String[] args) {
    Scanner ob =new Scanner(System.in);
        int year=ob.nextInt();
        if((year%4==0 && year%100!=0) || year%400==0)
            System.out.println("year is leap year ");
        else
            System.out.println("year is not leap year");
        ob.close();
    }
}
