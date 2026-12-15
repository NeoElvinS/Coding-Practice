import java.util.*;
public class cf742A{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        long n=sc.nextInt();
        if(n==0){
            System.out.print(1);
            return;
        }
        long rem=n%4;
        if(rem==1){
            System.out.print(8);
        }
        else if(rem==2){
            System.out.print(4);
        }
        else if(rem==3){
            System.out.print(2);
        }
        else{
            System.out.print(6);
        }
    }
}