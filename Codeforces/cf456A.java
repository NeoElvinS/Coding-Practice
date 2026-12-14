import java.util.*;
public class cf456A{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] a=new int[n];
        int[] b=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
            b[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            if(a[i]!=b[i]){
                System.out.print("Happy Alex");
                return;
            }
        }
        System.out.print("Poor Alex");
    }
}