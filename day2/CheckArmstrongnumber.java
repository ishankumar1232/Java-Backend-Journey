package day2;

import java.util.Scanner;

public class CheckArmstrongnumber {
    public static void main(String[] args) {
        Scanner ob =new Scanner(System.in);
       System.out.println("enter your number:"); 
       int n =ob.nextInt();
       int originalNo=n;
       int temp=n;
       int sum=0;
       int rem=0;
       int digit=0;
       while (temp>0) {
        
        digit++;
        temp=temp/10;
       }
       while (n>0) {
        rem=n%10;
         sum+=(int) Math.pow(rem, digit);
        n=n/10;
       }
   
       if (originalNo==sum) {
        System.out.println("Number is Armstrong");
        
       }else
        System.out.println("number is not Armstrong");
ob.close();
    }
}
