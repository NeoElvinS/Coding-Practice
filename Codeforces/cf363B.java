import java.util.*;
public class cf363B{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int l=0;
        int r=k-1;
        int sum=0;
        for(int i=l;i<=r;i++){
            sum+=arr[i];
        }
        int minsum=sum;
        int minidx=l;
        while(r+1<n){
            sum-=arr[l];
            l++;
            r++;
            sum+=arr[r];
            if(sum<minsum){
                minsum=sum;
                minidx=l;
            }
            
        }
        System.out.print(minidx+1);
        
    }
}
