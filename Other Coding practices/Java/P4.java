import java.util.*;
public class P4{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int br=(n%2==0)? n/2 : (n+1)/2;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(j<=br){
                    if(j%2==1 && i>=j && i<=n-j+1){
                        System.out.print(1);
                    }
                    else if(j%2==0 && i>=j && i<=n-j+1){
                        System.out.print(0);
                    }
                    else{
                        System.out.print(" ");
                    }
                    
                }
                else{
                    if(i>=n-j+1 && i<=j){
                        if((i%2==0 && j%2==0) || (i%2==1 && j%2==1)){
                            System.out.print(1);
                        }
                        else if((i%2==1 && j%2==0) || (i%2==0 && j%2==1)){
                            System.out.print(0);
                        }
                        
                    }
                    else{
                            System.out.print(" ");
                    }
                }

            }
            System.out.println();
            
        }
    }
}