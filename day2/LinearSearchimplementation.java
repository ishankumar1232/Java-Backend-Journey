package day2;

public class LinearSearchimplementation {
    public static void main(String[] args) {
       int arr[]={44,23,22,243,0};
        int index=0;
        int target=22;
        for (int value : arr) {
            if (value==target) {
                System.out.println("target found at index : " + index);
                break;
            }
            else
                System.out.println("element not found");
            index++;
        }
       
    }
}
