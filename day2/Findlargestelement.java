package day2;

public class Findlargestelement {
    public static void main(String[] args) {
        int arr[]={44,23,22,243,0};
       int largestelement=0;
for (int i = 0; i < arr.length; i++) {
    if (arr[i]>largestelement) {
        largestelement=arr[i];
    }
}
System.out.println("largest element in array : " + largestelement);
    }
    
}
