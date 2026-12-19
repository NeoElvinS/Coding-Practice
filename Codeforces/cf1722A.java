import java.util.*;
public class cf1722A{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0){
            char[] a={'T','i','m','u','r'};
            int n=sc.nextInt();
            char[] b=sc.next().toCharArray();
            Arrays.sort(a);
            Arrays.sort(b);
            if(Arrays.equals(a,b)){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
        
    }
}
