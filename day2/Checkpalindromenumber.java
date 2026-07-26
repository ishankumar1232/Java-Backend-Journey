package day2;

import java.util.Scanner;

 
public class Checkpalindromenumber {

    public static void main(String[] args) {
       Scanner ob =new Scanner(System.in);
       System.out.println("enter your number:"); 
       int n =ob.nextInt();
       int originalNo=n;
       int rev=0;
       int rem=0;
       while (n>0) {
        rem=n%10;
        rev=rev*10+rem;
        n=n/10;
       }
       if (originalNo==rev) {
        System.out.println("Number is Palindrome");
        
       }else
        System.out.println("number is not palindrome");
ob.close();
    }
}
