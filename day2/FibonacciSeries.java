package day2;

public class FibonacciSeries {
    public static void main(String[] args) {
        int n=10;
        int firstTerm=0;
        int  secondTerm=1;
         int nextTerm;
        for(int i=0;i<n;i++){
            System.out.println(firstTerm);
              nextTerm=firstTerm +  secondTerm;
            
            firstTerm=secondTerm;
            secondTerm=nextTerm;

        }
        
    }
}
