import java.util.*;
public class P43{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[][] arr=new int[n][n];
        int top=0;
        int bottom=n-1;
        int left=0;
        int right=n-1;
        int t=0;
        while(left<=right && top<=bottom){
            for(int i=left;i<=right;i++){
                arr[top][i]=++t;
            }
            top++;
            for(int i=top ;i<=bottom;i++){
                arr[i][right]=++t;
            }
            right--;
            if(top<=bottom){
                for(int i=right;i>=left;i--){
                    arr[bottom][i]=++t;
                    
                }
                bottom--;
            }
            if(left<=right){
                for(int i=bottom;i>=top;i--){
                    arr[i][left]=++t;
                    
                }
                left++;
            }
            
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.printf("%3d",arr[i][j]);
            }
            System.out.println();
        }
    }
}