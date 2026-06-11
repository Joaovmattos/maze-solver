/*
 * Name:        Joao Cruz
 * Course:      CSC205AB
 * Date:        April 17
 * Description: Maze solver that uses recursion to find a path from S to E
 * Inputs:      Randomly generated maze from MazeGenerator
 * Outputs:     Original maze, solved maze with path arrows, and step count
 */
public class Mazesolver {

    private char[][] maze;
    private int rows;
    private int cols;
    private int steps = 0;

    public Mazesolver(char[][] maze) {
        this.maze = maze;
        this.rows = maze.length;
        this.cols = maze[0].length;
    }

    // finds S and starts the recursion
    public boolean solve() {
        steps = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (maze[r][c] == 'S') {
                    return solveMaze(r, c, ' ');
                }
            }
        }

        System.out.println("No start found!!");
        return false;
    }
    /*
     * Recursive method that tries to find the exit.
     * Base cases: out of bounds, wall, already visited, or found E
     * Recursive case will mark cell, try all 4 directions, backtrack if needed
     */
    private boolean solveMaze(int row, int col, char dir) {

        // base cases
        if (row < 0 || row >= rows || col < 0 || col >= cols) return false;
        if (maze[row][col] == '#') return false;
        if (maze[row][col] != ' ' && maze[row][col] != 'S' && maze[row][col] != 'E')
            return false;

        if (maze[row][col] == 'E') {
            steps++;
            return true;
        }
        // mark as visited
        if (maze[row][col] != 'S') maze[row][col] = dir;
        steps++;

        // try all directions
        if (solveMaze(row - 1, col, '^')) return true;
        if (solveMaze(row + 1, col, 'v')) return true;
        if (solveMaze(row, col - 1, '<')) return true;
        if (solveMaze(row, col + 1, '>')) return true;

        // backtrack
        if (maze[row][col] != 'S') maze[row][col] = ' ';
        steps--;
        return false;
    }
    public int getSteps() {
        return steps;
    }
    public static void printMaze(char[][] maze) {
        for (char[] row : maze) {
            for (char c : row) System.out.print(c);
            System.out.println();
        }
    }
    public static void main(String[] args) {

        int[] sizes = {10, 20, 30};

        for (int size : sizes) {
            System.out.println("-- " + size + "x" + size + " Maze --");

            char[][] maze = MazeGenerator.generate(size, size);

            System.out.println("Original:");
            printMaze(maze);

            Mazesolver solver = new Mazesolver(maze);
            boolean solved = solver.solve();

            System.out.println("Solved:");
            printMaze(maze);

            if (solved) {
                System.out.println("Found the exit! Steps: " + solver.getSteps());
            } else {
                System.out.println("No solution found.");
            }

            System.out.println();
        }
    }
}
class MazeGenerator {

    public static char[][] generate(int rows, int cols) {
        if (rows % 2 == 0) rows++;
        if (cols % 2 == 0) cols++;

        char[][] maze = new char[rows][cols];

        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                maze[r][c] = '#';

        java.util.ArrayList<int[]> stack = new java.util.ArrayList<>();
        java.util.Random rand = new java.util.Random();

        maze[1][1] = ' ';
        stack.add(new int[]{1, 1});
        int[][] dirs = {{-2, 0}, {2, 0}, {0, -2}, {0, 2}};
        while (!stack.isEmpty()) {
            int[] cur = stack.get(stack.size() - 1);
            int r = cur[0];
            int c = cur[1];

            java.util.List<int[]> neighbors = new java.util.ArrayList<>();
            for (int[] d : dirs) {
                int nr = r + d[0], nc = c + d[1];
                if (nr > 0 && nr < rows - 1 && nc > 0 && nc < cols - 1 && maze[nr][nc] == '#')
                    neighbors.add(new int[]{nr, nc, r + d[0] / 2, c + d[1] / 2});
            }
            if (neighbors.isEmpty()) {
                stack.remove(stack.size() - 1);
            } else {
                int[] chosen = neighbors.get(rand.nextInt(neighbors.size()));
                maze[chosen[2]][chosen[3]] = ' '; // remove wall between
                maze[chosen[0]][chosen[1]] = ' '; // open the next cell
                stack.add(new int[]{chosen[0], chosen[1]});
            }
        }
        maze[1][1] = 'S';
        maze[rows - 2][cols - 2] = 'E';

        return maze;
    }
}