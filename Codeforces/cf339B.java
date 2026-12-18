import java.util.*;
public class cf339B{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int[] arr=new int[m];
        for(int i=0;i<m;i++){
            arr[i]=sc.nextInt();
        }
        long sum=arr[0]-1;
        for(int i=0;i<m-1;i++){
            if(arr[i+1]>=arr[i]){
                sum+=arr[i+1]-arr[i];
            }
            else{
                sum+=n-arr[i]+arr[i+1];
            }
        }
        System.out.print(sum);
    }

}