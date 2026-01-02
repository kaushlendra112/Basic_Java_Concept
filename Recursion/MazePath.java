class MazePath{
    public static void main(String args[]){
        int rows = 4;
        int cols = 4;

        boolean[][] isVisited = new boolean[rows][cols]; //false

        print(0, 0, rows-1, cols-1, "", isVisited);
    }

    private static void print(int sr, int sc, int er, int ec, String s, boolean[][] isVisited){
        if(sr<0 || sc<0) return;
        if(sr>er || sc>ec) return;
        if(isVisited[sr][sc]) return;
        if(sr == er && sc == ec){
            System.out.println(s);
            return;
        }

        isVisited[sr][sc] = true;
        print(sr+1, sc, er, ec, s+"D", isVisited); //go Down
        print(sr, sc+1, er, ec, s+"R", isVisited); //go Right
        print(sr-1, sc, er, ec, s+"U", isVisited); //go Up
        print(sr, sc-1, er, ec, s+"L", isVisited); //go Left
        isVisited[sr][sc] = false; //Arrays are pass by ref.
    }
}