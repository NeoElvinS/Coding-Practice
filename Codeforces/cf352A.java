import java.util.*;
public class cf352A{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int c5=0;
        int c0=0;
        for(int i=0;i<n;i++){
            int a=sc.nextInt();
            if(a==0){
                c0++;
            }
            else{
                c5++;
            }
        }
        if(c0<1){
            System.out.print(-1);
            return;
        }
        if(c5>=9){
            int num5=(c5/9)*9;
            for(int i=0;i<num5;i++){
                System.out.print(5);
            }
            for(int i=0;i<c0;i++){
                System.out.print(0);
            }
        }
        else{
            System.out.print(0);
        }
    }
}