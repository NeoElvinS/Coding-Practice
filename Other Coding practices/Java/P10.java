import java.util.*;
public class P10{
    public static void main(String[] args){
        char[] arr={'p','y','t','h','o','n'};
        int n=arr.length;
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print(arr[j]+" ");
            }
            System.out.println();
        }

    }
}