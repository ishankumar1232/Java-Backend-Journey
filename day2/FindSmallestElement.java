package day2;

public class FindSmallestElement {
     public static void main(String[] args) {
        int arr[]={44,23,22,243,0};
       int smallestelement=0;
for (int i = 0; i < arr.length; i++) {
    if (arr[i]<smallestelement) {
        smallestelement=arr[i];
    }
}
System.out.println("smallest element in array : " + smallestelement);
}
}
