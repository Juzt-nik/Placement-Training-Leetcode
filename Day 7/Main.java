//Return if the path exsists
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

//Count the number of paths
import java.util.*;
class Main{
    int n, m;
    public int move(int[][] maze, int row, int col) {
        if (row >= n || col >= m || maze[row][col] == 1) 
            return 0;
        if (row == n - 1 && col == m - 1)
            return 1;
            
        return move(maze, row, col + 1) + move(maze, row + 1, col);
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

//Return any one path
import java.util.*; 
class Main{
    int n, m;
    public boolean move(int[][] maze, int row, int col, List<List<Integer>> path) {
        if (row >= n || col >= m || maze[row][col] == 1) 
            return false;
        path.add(Arrays.asList(row, col));
        if (row == n - 1 && col == m - 1)
            return true;
            
        if (move(maze, row, col + 1, path) || move(maze, row + 1, col, path))
            return true;
        
        path.remove(path.size() - 1);
        return false;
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
        List<List<Integer>> path = new ArrayList<>();
        if(ob.move(matrix, 0, 0, path)){
            System.out.println(path);
        } else {
            System.out.println("No path found");
        }
    }
}   

//return all paths
import java.util.*;
class Main{
    int n, m;
    public void move(int[][] maze, int row, int col, List<List<Integer>> path, List<List<List<Integer>>> allPaths) {
        if (row >= n || col >= m || maze[row][col] == 1) 
            return;
        path.add(Arrays.asList(row, col));
        if (row == n - 1 && col == m - 1) {
            allPaths.add(new ArrayList<>(path));
        } else {
            move(maze, row, col + 1, path, allPaths);
            move(maze, row + 1, col, path, allPaths);
        }
        path.remove(path.size() - 1);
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
        List<List<Integer>> path = new ArrayList<>();
        List<List<List<Integer>>> allPaths = new ArrayList<>();
        ob.move(matrix, 0, 0, path, allPaths);
        System.out.println(allPaths);
    }
}