import java.util.*;
public class P22{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=n;i>=1;i--){
            for(int j=n*(i-1)+1;j<=n*i;j++){
                System.out.print(j);
                if(j!=n*i){
                    System.out.print("*");
                }
            }
            System.out.println();
        }
    }
}