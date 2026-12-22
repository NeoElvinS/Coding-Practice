package Java;

import java.util.*;

public class p46 {
    public static void main(String[] args) {
        int n = 8;
        int[][] p = new int[n][n];
        for (int i = 0; i < n; i++) {
            p[i][0] = 1;
            for (int j = 1; j <= i; j++) {
                p[i][j] = p[i - 1][j - 1] + p[i - 1][j];
            }
        }
        for (int i = 0; i < n; i++) {
            for (int s = 0; s < n - 1 - i; s++) System.out.print(" ");
            for (int j = 0; j <= i; j++) {
                System.out.print(p[i][j] % 2 == 1 ? "* " : "  ");
            }
            System.out.println();
        }
    }
}