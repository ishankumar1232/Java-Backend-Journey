package day1;

/**
 * SimpleInterestCalculator
 */
import java.util.Scanner;
public class SimpleInterestCalculator {

    public static void main(String[] args) {
        Scanner ob =new Scanner(System.in);
        double p,r,t,SimpleInterest;
        System.out.println("enter priciple amount :");
        p=ob.nextDouble();
        System.out.println("enter rate :");
         r=ob.nextDouble();
        System.out.println("enter time:");
         t=ob.nextDouble();
         SimpleInterest=(p*r*t)/100.0;
         System.out.println("SimpleInterest="+ SimpleInterest);
         ob.close();
    }
}