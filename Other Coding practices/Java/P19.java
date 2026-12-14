import java.util.*;
public class P19{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int prev=1;
        for(int i=1;i<=n;i++){
            for(int k=1;k<=n-i;k++){
                System.out.print(" ");
            }
            int tot=i*2-1;
            for(int j=1;j<=tot;j++){ 
                if(tot==1){
                    System.out.print(prev+" ");
                    break;
                }
                if(j<(tot+1)/2){
                    prev+=2;
                    System.out.print(prev+" ");
                }
                else if(j==(tot+1)/2){
                    System.out.print((prev*2+2)*(i-1)+" ");
                }
                
                else if(j>(tot+1)/2){
                    prev+=2;
                    System.out.print(prev+" ");
                }
                
            }
            System.out.println();
        }

    }
}