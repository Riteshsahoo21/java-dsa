import java.util.*;
class BubbleSort{
    public void bubblesort(int[] arr){
          int n=arr.length;
          for(int i=n-1;i>=0;i--){
            for(int j=0;j<=i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
                }
            }
            System.out.println("the new array after sorting is :");
            for(int nums:arr){
                System.out.print(nums+ " ");
            }
            System.out.println();
          }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter size of array:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter array elements :");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        BubbleSort bkl = new BubbleSort();
        bkl.bubblesort(arr);
    }
}
