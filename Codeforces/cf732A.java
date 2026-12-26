import java.util.*;
public class cf732A{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int k=sc.nextInt();
        int r=sc.nextInt();
        for(int i=1;i<=10;i++){
            int cost=k*i;
            int rem=cost%10;
            if(rem==0 || rem==r){
                System.out.print(i);
                return;
            }
            
        }
    }
}