import java.util.*;
public class cf1141A{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        if(m%n!=0){
            System.out.print(-1);
            return;
        }
        int r=m/n;
        int count=0;
        while(true){
            if(r%2==0){
                r=r/2;
                count++;
            }
            else{
                break;
            }
            
        }
        while(true){
            if(r%3==0){
                r=r/3;
                count++;
            }
            else{
                break;
            }
            
        }
        if(r==1){
            System.out.print(count);
        }
        else{
            System.out.print(-1);
        }
        
    }
}