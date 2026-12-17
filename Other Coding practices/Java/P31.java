package Java;

import java.util.*;
public class P31{
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    for(int i=1;i<=n;i++){
        for(int j=1;j<=i;j++){
            System.out.print(j+" ");
        }
        for(int k=1;k<=(n-i)*2;k++){
            System.out.print("  ");
        }
        for(int j=i;j>=1;j--){
            System.out.print(j+" ");
        }
        System.out.println();
    }
    for(int i=n-1;i>=1;i--){
        for(int j=1;j<=i;j++){
            System.out.print(j+" ");
        }
        for(int k=1;k<=(n-i)*2;k++){
            System.out.print("  ");
        }
        for(int j=i;j>=1;j--){
            System.out.print(j+" ");
        }
        System.out.println();
    }
    }
}


