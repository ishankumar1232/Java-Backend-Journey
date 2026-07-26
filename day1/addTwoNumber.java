package day1;

/**
 * add two number
 */
import java.util.Scanner;
public class addTwoNumber{

    public static void main(String args[]){
        Scanner ob = new Scanner(System.in);
        System.out.println("ente two no:");
       int a= ob.nextInt();
       int b= ob.nextInt();
       int c=a+b;
        System.out.println("sum ="+c);
        ob.close();
    }

    
}