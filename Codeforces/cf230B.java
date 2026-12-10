import java.util.*;
public class cf230B{
    public static void main(String[] args){
        int max=1000001;
        boolean[] prime=new boolean[max];
        Arrays.fill(prime,true);
        prime[0]=false;
        prime[1]=false;
        for(int i=0;i<1001;i++){
            if(prime[i]){
                for(int j=i*i;j<max;j+=i){
                    prime[j]=false;
                }
            }
        }
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            long x=sc.nextLong();
            long root=(long) Math.sqrt(x);
            if(root*root==x && prime[(int)root]){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
    }
}