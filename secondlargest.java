import java.util.Scanner;
import java.util.Arrays;
import java.util.*;
class solution{
    public static void java(int arr[],int n){
        int i;
        for (i=0;i<n;i++){
            System.out.println(arr[i]);
        }
        Arrays.sort(arr);
        int second_largest= Integer.MIN_VALUE;

        int largest = arr[arr.length -1];
        for(i=0;i<n;i++){
            if(arr[i]>second_largest && arr[i]!=largest)
            second_largest= arr[i];
        }
         System.out.println("second largest is " +second_largest);
        }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter size of array");
        int n= sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter array");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        java(arr,n);
    }
}