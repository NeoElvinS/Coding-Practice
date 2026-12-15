import java.util.*;
public class cf1690D{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        for(int j=0;j<t;j++){
            int n=sc.nextInt();
            int k=sc.nextInt();
            char[] arr=sc.next().toCharArray();
            int wc=0;
            for(int i=0;i<k;i++){
                if(arr[i]=='W'){
                    wc++;
                }

            }
            int min=wc;
            for(int i=k;i<n;i++){
                if(arr[i-k]=='W'){
                    wc--;
                }
                if(arr[i]=='W'){
                    wc++;

                }
                min=Math.min(min,wc);
            }
            System.out.println(min);
            
        }
    }
}