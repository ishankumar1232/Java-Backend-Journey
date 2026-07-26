package day1;
import java.util.Scanner;
public class SimpleCalculatorusingswitch {
    public static void main(String[] args) {
   Scanner ob=new Scanner(System.in);
   System.out.println("enter two numbers");
        int a=ob.nextInt();
        int b=ob.nextInt();
        System.out.println("enter fuction");
        char cal=ob.next().charAt(0);


        switch(cal){
             case '+':
                System.out.println("Result = " + (a + b));
                break;  
                
            case '-':
                System.out.println("Result = " + (a - b));
                break;
                
            case '*':
                System.out.println("Result = " + (a * b));
                break;
                
            case '/':
                if (b != 0) {
                    System.out.println("Result = " + (a / b));
                } else {
                    System.out.println("Error: Cannot divide by zero!");
                }
                break;
                
            default:
                System.out.println("Error: Invalid operator chosen.");
                break;

        }
        ob.close();
        }
       
    }

