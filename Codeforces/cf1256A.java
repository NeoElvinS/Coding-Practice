import java.util.*;
public class cf1256A{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0){
            int a=sc.nextInt();
            int b=sc.nextInt();
            int n=sc.nextInt();
            int s=sc.nextInt();
            int x=Math.min(a,s/n);
            int rem=s-(x*n);
            if(rem<=b){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
    }
}