package day2;

import java.util.Scanner;

public class FindGCDoftwonumbers {
public static void main(String[] args) {
    Scanner ob=new Scanner(System.in);
    System.out.println("enter 1st no-->");
    int a=ob.nextInt();
    System.out.println("enter 1st no-->");
       int b=ob.nextInt();
    

while (a!=0) {
    int temp=b%a;
    b=a;
    a=temp;
}
System.out.println("GCD ="+ b );
ob.close();
}
}
