import java.util.*;
public class P3{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int k=1;k<=n-i;k++){
                System.out.print(" ");
            }
            for(int j=i;j<=i*2-1;j++){
                System.out.print(j+" ");
            }
            for(int j=i*2-2;j>=i;j--){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }

}