package Java;

import java.util.*;

public class P44{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            for (int k = 0; k < n - i - 1; k++) {
                System.out.print(" ");
            }

            int width = 2 * (n - 1) + 2 * i;
            for (int j = 0; j <= width; j++) {
                if (j == 0 || j == 2 * i || j == 2 * (n - 1) || j == width) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}