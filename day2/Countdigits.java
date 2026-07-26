package day2;

import java.util.Scanner;

public class Countdigits {
    public static void main(String[] args) {
        
    Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        
        int count=0;
        System.out.println("number number-->" + n);
        for(;n>0;n=n/10)
        {
            count++;
        }
        
        System.out.println("count ="+count);
        sc.close();
    }
}

