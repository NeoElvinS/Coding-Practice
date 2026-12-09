import java.util.*;
public class P2{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=n;i>=1;i--){
            for(int k=n;k>i;k--){
                System.out.print(" ");
            }
            if(i%2==0){
                for(int j=i;j>=1;j--){
                    System.out.print(j+" ");
                }
            }
            else{
                for(int j=1;j<=i;j++){
                    System.out.print(j+" ");
                }
            }
            System.out.println();

        }
        
    }
}