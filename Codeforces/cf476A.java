import java.util.*;
public class cf476A{
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int m=sc.nextInt();
    if(n<m){
        System.out.print(-1);
        return;
    }
    int steps=(n%2==0)? n/2:(n+1)/2;
    boolean flag=true;
    for(int i=steps;i<=10000;i++){
        if(i%m==0){
            System.out.print(i);
            flag=false;
            break;
        }
    }
    if(flag){
        System.out.print(-1);
    }
    }
 
}