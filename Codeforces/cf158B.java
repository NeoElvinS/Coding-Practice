import java.util.*;
public class cf158B{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int c1=0,c2=0,c3=0,c4=0;
        for(int i=0;i<n;i++){
            int a=sc.nextInt();
            if(a==1){
                c1++;
            }
            else if(a==2){
                c2++;
            }
            else if(a==3){
                c3++;
            }
            else{
                c4++;
            }
        }
        int tot=0;
        tot+=c4;
        tot+=c3;
        c1=Math.max(0,c1-c3);
        if(c2%2==0){
            tot+=c2/2;
        }
        else{
            tot+=(c2-1)/2+1;
            c1=Math.max(0,c1-2);
        }
        tot+=(c1+3)/4;
        System.out.print(tot);
    }
}
