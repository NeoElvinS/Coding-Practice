import java.util.*;
public class cf268B{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int ans=0;
        for(int i=1;i<=n;i++){
            ans+=i*(n-i)+1;
        }
        System.out.print(ans);
    }
}