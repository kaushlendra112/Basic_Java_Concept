public class MazePathB {
    public static void main(String[] args) {
        int[][] maze = {{1,0,1,1},{1,1,1,1},{1,1,0,1}}; //0 => Obstacles
        int rows = maze.length;
        int cols = maze[0].length;
        
        print(0, 0, rows-1, cols-1, "", maze);
    }

    private static void print(int sr, int sc, int er, int ec, String s, int[][] maze){
        if(sr<0 || sc<0) return;
        if(sr>er || sc>ec) return;
        if(maze[sr][sc] == 0 || maze[sr][sc] == 2) return;
        if(sr == er && sc == ec){
            System.out.println(s);
            return;
        }
        maze[sr][sc]++;
        print(sr+1, sc, er, ec, s+"D", maze); //Down
        print(sr, sc+1, er, ec, s+"R", maze); //Right
        print(sr-1, sc, er, ec, s+"U", maze); //Up
        print(sr, sc-1, er, ec, s+"L", maze); //Left
        maze[sr][sc]--;
    }
}
