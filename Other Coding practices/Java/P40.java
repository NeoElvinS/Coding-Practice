package Java;

import java.util.*;
public class P40{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int ref1=1;
        int ref2=n*(n+1);
        for(int i=n;i>=1;i--){
            for(int k=1;k<=n-i;k++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print(ref1+" ");
                ref1++;
            }
            System.out.print("  ");
            int t=ref2-i+1;
            for(int j=t;j<=ref2;j++){
                System.out.print(j+" ");
            }
            ref2=t-1;
            System.out.println();
        }
    }
}
