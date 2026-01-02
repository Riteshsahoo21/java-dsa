import java.util.*;
class missingelement{
    public void missnumber(int[] arr){
        int n=arr.size();
        for(int i=1;i<=n;i++){
            boolean found = false;
            for(int j=0;j<n-1;j++){
                if (arr[j]==i)
                 boolean found =true;
                 break;
            }
        }
    }
}