import java.util.*;
public class cf75A{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=a+b;
        String sta=String.valueOf(a).replace("0","");
        String stb=String.valueOf(b).replace("0","");
        String stc=String.valueOf(c).replace("0","");
        int ia=Integer.parseInt(sta);
        int ib=Integer.parseInt(stb);
        int ic=Integer.parseInt(stc);
        int cc=ia+ib;
        System.out.print((cc==ic) ? "YES" : "NO");
    }
}