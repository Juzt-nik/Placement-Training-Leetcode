
import java.util.*;
public class Main {
    int n, m;
    public boolean move(int[][] maze, int row, int col) {
        if (row >= n || col >= m || maze[row][col] == 1) 
            return false;
        if (row == n - 1 && col == m - 1)
            return true;
            
        return move(maze, row, col + 1) || move(maze, row + 1, col);
    }
    public static void main(String[] args) {
        Main ob = new Main();
        int[][] matrix = {
            {0, 0, 0, 0},
            {0, 1, 0, 0},
            {0, 1, 1, 0},
            {0, 0, 0, 0}
        };
        ob.n = matrix.length;
        ob.m = matrix[0].length;
        System.out.println(ob.move(matrix, 0, 0));
    }
}
