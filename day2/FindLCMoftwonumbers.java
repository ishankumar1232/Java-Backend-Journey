package day2;

import java.util.Scanner;

public class FindLCMoftwonumbers {
    public static void main(String[] args) {
         Scanner ob=new Scanner(System.in);
    System.out.println("enter 1st no-->");
    int a=ob.nextInt();
    System.out.println("enter 1st no-->");
       int b=ob.nextInt();
    
        int max = Math.max(a, b);

while (true) {
    if (max % a == 0 && max % b == 0) {
        System.out.println("LCM = " + max);
        break;
    }
    max++;
}
ob.close();
    }
}
