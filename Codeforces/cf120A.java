import java.io.*;
import java.util.*;
 
public class cf120A {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("input.txt"));
        PrintWriter out = new PrintWriter(new File("output.txt"));
 
        String side = sc.next();
        int n = sc.nextInt();
 
        if ((side.equals("front") && n == 2) || (side.equals("back") && n == 1)) {
            out.print('R');
        } else if ((side.equals("front") && n == 1) || (side.equals("back") && n == 2)) {
            out.print('L');
        }
 
        out.close();
    }
}