package Java;
import java.util.*;
public class P39{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n*n];
        int t=2;
        int idx=0;
        while(idx<n*n){
            boolean flag=true;
            for(int i=2;i<=(int)Math.sqrt(t);i++){
                if(t%i==0){
                    flag=false;
                }
            }
            if(flag){
                arr[idx++]=t;
            }
            t++;
        }
        int ptr=0;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(arr[ptr]+" ");
                ptr++;
            }
            System.out.println();
        }
    }
}
