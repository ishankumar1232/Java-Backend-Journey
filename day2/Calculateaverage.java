package day2;
/*Calculate average. */
public class Calculateaverage {
    public static void main(String[] args) {
        int arr[]={22,22,22,23,22};
        int avg;
        int sum=0;
        for (int value : arr) {
            sum+=value;
            
        }
        avg=(int) sum/arr.length;

        System.out.println("average = "+ avg);
    }
}
