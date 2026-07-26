package day2;
import java.util.Scanner;
public class Printevennumbers {
    public static void main(String[] args) {
        Scanner ob=new Scanner(System.in);
        System.out.println("even no upto");
         int n=ob.nextInt();
        for(int i=0;i<n;i++){
            if(i%2==0)
                System.out.println(i);
        }
        ob.close();
    }
}
