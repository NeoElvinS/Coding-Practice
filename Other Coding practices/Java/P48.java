package Java;
import java.util.*;
public class P48 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int t=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print((int)Math.pow(t++,2)+" ");
            }
            System.out.println();
        }
    }
    
}
