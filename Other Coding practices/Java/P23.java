import java.util.*;
public class P23{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=n/2;i++){
            for(int j=n*(i-1)+1;j<=n*i;j++){
                System.out.print(j);
                if(j!=n*i){
                    System.out.print("*");
                }
            }
            System.out.println();
            for(int j=n*(i+1)+1;j<=n*(i+2);j++){
                System.out.print(j);
                if(j!=n*(i+2)){
                    System.out.print("*");
                }
            }
            System.out.println();
        }
    }
}