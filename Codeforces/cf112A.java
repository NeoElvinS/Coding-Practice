import java.util.*;
public class cf112A{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        char[] a=sc.next().toLowerCase().toCharArray();
        char[] b=sc.next().toLowerCase().toCharArray();
        int min=Math.min(a.length,b.length);
        for(int i=0;i<min;i++){
            if(a[i]<b[i]){
                System.out.print(-1);
                return;
            }
            else if(b[i]<a[i]){
                System.out.print(1);
                return;
            }
        }
        if (a.length < b.length){
            System.out.println(-1);
        }
        else if (a.length > b.length){
            System.out.println(1);
        }
        else{
            
        System.out.println(0);
        }
    }
}