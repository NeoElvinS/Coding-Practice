package Java;
import java.util.*;
public class P32 {
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    for(int i=1;i<=n;i++){
        for(int k=1;k<=n-i;k++){
            System.out.print(" ");
        }
        System.out.print(1);
        for(int k=1;k<=(i-1)*2-1;k++){
            System.out.print(" ");
        }
        if(i!=1){
            System.out.print(1);
        }
        System.out.println();
    }

    for(int i=n-1;i>=1;i--){
        for(int k=1;k<=n-i;k++){
            System.out.print(" ");
        }
        System.out.print(1);
        for(int k=1;k<=(i-1)*2-1;k++){
            System.out.print(" ");
        }
        if(i!=1){
            System.out.print(1);
        }
        System.out.println();
    }
    }
    
}
