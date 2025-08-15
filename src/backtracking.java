import java.util.*;
public class backtracking {
    public static void main(String[] args) {
       //System.out.println(count(3,3));
        //System.out.println(count1("",3,3));

        // boolean[][] maze={
        //     {true,true,true},{true,true,true},{true,true,true}
        // };
        // int[][] path=new int[maze.length][maze[0].length];
        // allpathprint("",maze,0,0,path,1);

        // allpath("",maze,0,0);
        int n=3;
        boolean[][] board=new boolean[n][n];
        // System.out.println(nqueen(board,0));
        knight(board,0,0,3);
       
    }
    public static int count(int r,int c){
        if(r==1 || c==1){
            return 1;
        }
        return count(r-1,c)+count(r,c-1);
    }

    public static ArrayList<String> count1(String p,int r,int c){
        if(r==1 && c==1){
            ArrayList<String> list=new ArrayList<>();
            list.add(p);
           
            return list;
        }
        ArrayList<String> list=new ArrayList<>();
        if(r>1){
            list.addAll(count1(p+"d",r-1,c));
        }
        if(c>1){
            list.addAll(count1(p+"r",r,c-1));
        }
        return list;
    }

    public static void allpath(String p,boolean[][] maze,int r,int c){
        if(r==maze.length-1 && c==maze[0].length-1){
            System.out.println(p);
            return;
        }
        if(!maze[r][c]){
            return;
        }

        maze[r][c] = false;

        if(r<maze.length-1){
            allpath(p+"d",maze,r+1,c);
        }
        if(c<maze[0].length-1){
            allpath(p+"r",maze,r,c+1);
        }
        if(r>0){
            allpath(p+"u",maze,r-1,c);
        }
        if(c>0){
            allpath(p+"l",maze,r,c-1);
        }

       maze[r][c]=true;
    }

     public static void allpathprint(String p,boolean[][] maze,int r,int c,int[][] path,int step){
        if(r==maze.length-1 && c==maze[0].length-1){
            for(int[] arr:path){
            System.out.println(Arrays.toString(arr));
            }
            System.out.println(p);
            System.out.println();
            return;
        }
        if(!maze[r][c]){
            return;
        }

        maze[r][c] = false;
        path[r][c]=step;
        if(r<maze.length-1){
            allpathprint(p+"d",maze,r+1,c,path,step+1);
        }
        if(c<maze[0].length-1){
            allpathprint(p+"r",maze,r,c+1,path,step+1);
        }
        if(r>0){
            allpathprint(p+"u",maze,r-1,c,path,step+1);
        }
        if(c>0){
            allpathprint(p+"l",maze,r,c-1,path,step+1);
        }

       maze[r][c]=true;
       path[r][c]=0;
    }


    public static int nqueen(boolean[][] board,int row){
        if(row==board.length){
            display1(board);
            System.out.println();
            return 1;
        }
        int count=0;
        for(int col=0;col<board.length;col++){
            if(issafe(board,row,col)){
                board[row][col]=true;
                count+=nqueen(board,row+1);
                board[row][col]=false;
            }
        }
        return count;
    }
    public static boolean issafe(boolean[][] board,int row,int col){
        for(int i=0;i<row;i++){
            if(board[i][col]){
                return false;
            }
        }
        int maxleft=Math.min(row,col);
        for(int i=1;i<=maxleft;i++){
            if(board[row-i][col-i]){
                return false;
            }
        }
        int maxright=Math.min(row,board.length-col-1);
        for(int i=1;i<=maxright;i++){
            if(board[row-i][col+i]){
                return false;
            }
        }
        return true;
    }
        public static void display1(boolean[][] board){
            for(boolean[] row:board){
                for(boolean element:row){
                    if(element){
                        System.out.print("Q ");
                    }
                    else{
                        System.out.print("X ");
                    }
                }
                System.out.println();
            
        }
    }


    public static void knight(boolean[][] board, int row, int col, int knights) {
        if (knights == 0) {
            display(board);
            System.out.println();
            return;
        }

        if (row == board.length - 1 && col == board.length) {
            return;
        }

        if (col == board.length) {
            knight(board, row + 1, 0, knights);
            return;
        }

        if (isSafe(board, row, col)) {
            board[row][col] = true;
            knight(board, row, col + 1, knights - 1);
            board[row][col] = false;
        }

        knight(board, row, col + 1, knights);
    }

    private static boolean isSafe(boolean[][] board, int row, int col) {
        if (isValid(board, row - 2, col - 1)) {
            if (board[row - 2][col - 1]) {
                return false;
            }
        }

        if (isValid(board, row - 1, col - 2)) {
            if (board[row - 1][col - 2]) {
                return false;
            }
        }

        if (isValid(board, row - 2, col + 1)) {
            if (board[row - 2][col + 1]) {
                return false;
            }
        }

        if (isValid(board, row - 1, col + 2)) {
            if (board[row - 1][col + 2]) {
                return false;
            }
        }

        return true;
    }

    // do not repeat yourself, hence created this function
    static boolean isValid(boolean[][] board, int row, int col) {
        if (row >= 0 && row < board.length && col >= 0 && col < board.length) {
            return true;
        }
        return false;
    }

    public static void display(boolean[][] board) {
        for(boolean[] row : board) {
            for(boolean element : row) {
                if (element) {
                    System.out.print("K ");
                } else {
                    System.out.print("X ");
                }
            }
            System.out.println();
        }
    }

    
}
