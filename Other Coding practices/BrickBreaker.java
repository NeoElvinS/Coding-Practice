import java.util.*;
public class BrickBreaker{
    static int rows=7,cols=7;
    static int[][] bricks=new int[rows][cols];
    static int ballRow=rows-1;
    static int ballCol=cols/2;
    static int lives=5;
    static int bricksLeft=0;

    static void printBoard(){
        for(int r=0;r<rows;r++){
            for(int c=0;c<cols;c++){
                if(r==ballRow && c==ballCol){
                    System.out.print("o ");
                }
                else if(bricks[r][c]>0){
                    System.out.print(bricks[r][c]+" ");
                }
                else if(r==0 || c==0 || c==cols-1){
                    System.out.print("w ");
                }
                else if(r==rows-1){
                    System.out.print("g ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        System.out.println("Lives: "+lives+" Bricks left: "+bricksLeft+"\n");
    }

    static void move(int dc){
        int dr=-1;
        int r=ballRow;
        int c=ballCol;
        while(true){
            if(c+dc<=0 || c+dc>=cols-1){
                dc=-dc;
            }
            if(r+dr<=0){
                dr=-dr;
            }
            int nr=r+dr;
            int nc=c+dc;
            if(bricks[nr][nc]>0){
                bricks[nr][nc]--;
                if(bricks[nr][nc]==0){
                    bricksLeft--;
                }
                ballRow=rows-1;
                ballCol=nc;
                printBoard();
                return;
            }
            r=nr;
            c=nc;
            ballRow=r;
            ballCol=c;
            boolean onGround=(r==rows-1);
            if(onGround){
                lives--;
            }
            printBoard();
            if(onGround){
                System.out.print("Missed! Lost a life!\n");
                return;
            }
        }
    }
    public static void main(String[] args){
        for(int r=2;r<=3;r++){
            for(int c=2;c<=4;c++){
                bricks[r][c]=2;
                bricksLeft++;
            }
        }
        Scanner sc=new Scanner(System.in);
        printBoard();
        while(lives>0 && bricksLeft>0){
            System.out.print("Enter st / lt / rt : ");
            String s=sc.next();
            if(s.equals("st")){
                move(0);
            }
            else if(s.equals("lt")){
                move(-1);
            }
            else if(s.equals("rt")){
                move(1);
            }
            else{
                System.out.println("Invalid Input!");
            }
        }
        System.out.println((bricksLeft==0) ? "You Won!" : "Game Over!");
        sc.close();
    }
}