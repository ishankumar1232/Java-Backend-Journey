package day2;

import java.util.Scanner;

public class Sumofdigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int rem=0;
        int sum=0;
        System.out.println("number number-->" + n);
        for(;n>0;n=n/10)
        {
            rem=n%10;
        sum=sum+rem;
        }
        
        System.out.println("sum ="+sum);
        sc.close();
    }
}
