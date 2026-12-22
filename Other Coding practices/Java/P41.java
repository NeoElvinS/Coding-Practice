package Java;

import java.util.*;
public class P41 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int t=0;
        for(int i=1;i<=n;i++){
            t=t+i;
            if(i%2==0){
                for(int j=t;j>=t-i+1;j--){
                    System.out.print(j+" ");
                        
                }
            }
            else{
                for(int j=t-i+1;j<=t;j++){
                    System.out.print(j+" ");
                }
                
            }
            System.out.println();
        }
    }
}
