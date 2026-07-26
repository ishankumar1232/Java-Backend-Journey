package day2;
 
import java.util.Scanner;
public class ReverseAnumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int rem=0;
        int reversenumber=0;
        System.out.println("number before reverse-->" + n);
        for(;n>0;n=n/10)
        {
            rem=n%10;
         reversenumber = (reversenumber * 10) + rem;
        }
        System.out.println("no after reverse");
        System.out.println(reversenumber);
        sc.close();
    }
}
