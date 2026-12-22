package Java;
import java.util.*;
public class P45 {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[][] mat = new int[n][n];

        int num = 1;
        int maxsum = 2 * n - 2;

        for (int sum = 0; sum <= maxsum; sum++) {
            if (sum % 2 == 1) {
                int c = Math.min(sum, n - 1);
                int r = sum - c;

                while (c >= 0 && r < n) {
                    mat[r][c] = num++;
                    r++;
                    c--;
                }
            } 
            else {
                int r = Math.min(sum, n - 1);
                int c = sum - r;

                while (r >= 0 && c < n) {
                    mat[r][c] = num++;
                    r--;
                    c++;
                }
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++)
                System.out.printf("%3d", mat[i][j]);
            System.out.println();
        }
    }
} 
