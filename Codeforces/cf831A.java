
import java.util.*;
public class cf831A{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int i=0;
        while(i+1<n && arr[i]<arr[i+1]){
            i++;
        }
        while(i+1<n && arr[i]==arr[i+1]){
            i++;
        }
        while(i+1<n && arr[i]>arr[i+1]){
            i++;
        }
        if(i==n-1){
            System.out.print("YES");
        }
        else{
            System.out.print("NO");
        }
    }
}