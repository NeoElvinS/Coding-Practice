import java.util.*;
public class cf1916B{
    static long gcd(long a,long b){
        while(b!=0){
            long temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        for(int i=0;i<t;i++){
            long a=sc.nextInt();
            long b=sc.nextInt();
            if(b%a==0){
                System.out.println((b*b)/a);
            }
            else{
                System.out.println((b*a)/gcd(a,b));
            }
            
        }
        
    }
}