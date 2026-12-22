package Java;
import java.util.*;
public class P52 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <=n; i++) {
            for (int j = 1; j<= 2*n-1; j++) {
                System.out.print(Math.max(Math.abs(n-i),Math.abs(n-j))+1);
            }
            System.out.println();
        }
    }
}