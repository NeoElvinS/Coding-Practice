package Java;
import java.util.*;
public class P49 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            System.out.print(i+" ");
            int t=i;
            for(int j=n-1;j>=n-i+1;j--){
                t=t+j;
                System.out.print(t+" ");
            }
            System.out.println();
        }
    }
    
}
