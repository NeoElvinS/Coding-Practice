package Java;
import java.util.*;
public class P47 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int k=1;k<=n-i;k++){
                System.out.print(" ");
            }
            System.out.print(1);
            for(int k=1;k<=2*i-2;k++){
                System.out.print(" ");
            }
            if(i!=1){
                System.out.print(i);
            }
            System.out.println();
        }
    }
    
}
