package Java;
import java.util.*;
public class P51{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        char[][] arr=new char[n][n];
        int top=0;
        int bottom=n-1;
        int left=0;
        int right=n-1;
        int t=0;
        while(left<=right && top<=bottom){
            for(int i=left;i<=right;i++){
                arr[top][i]=(char)(t+'a');
                t++;
            }
            top++;
            for(int i=top ;i<=bottom;i++){
                arr[i][right]=(char)(t+'a');
                t++;
            }
            right--;
            if(top<=bottom){
                for(int i=right;i>=left;i--){
                    arr[bottom][i]=(char)(t+'a');
                    t++;
                    
                }
                bottom--;
            }
            if(left<=right){
                for(int i=bottom;i>=top;i--){
                    arr[i][left]=(char)(t+'a');
                    t++;
                    
                }
                left++;
            }
            
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}