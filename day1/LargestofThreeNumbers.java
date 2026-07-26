package day1;

public class LargestofThreeNumbers {
    public static void main(String[] args) {
        int a=20;
        int b=30;
        int c=40;
        if(a>b && a>c)
            System.out.println("a is largest");
        else if(c>b && c>a)
            System.out.println("c is largest");
        else
             System.out.println("b is largest");
        
    }
}
