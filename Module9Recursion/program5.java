package Module9Recursion;

public class program5 {
    static int N = 4;

    // Function to print the solution matrix
    static void printSolution(int sol[][]) {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++)
                System.out.print(sol[i][j] + " ");
            System.out.println();
        }
    }

    // Check if x,y is a valid move
    static boolean isSafe(int maze[][], int x, int y) {
        return (x >= 0 && x < N && y >= 0 && y < N && maze[x][y] == 1);
    }

    // Recursive utility function to solve the maze
    static boolean solveMazeUtil(int maze[][], int x, int y, int sol[][]) {
        // If destination is reached
        if (x == N - 1 && y == N - 1 && maze[x][y] == 1) {
            sol[x][y] = 1;
            return true;
        }

        if (isSafe(maze, x, y)) {
            // Mark x,y as part of solution path
            sol[x][y] = 1;

            // Move forward in x direction
            if (solveMazeUtil(maze, x + 1, y, sol))
                return true;

            // Move down in y direction
            if (solveMazeUtil(maze, x, y + 1, sol))
                return true;

            // If neither move works, backtrack
            sol[x][y] = 0;
            return false;
        }
        return false;
    }

    // Main function to solve the maze
    static void solveMaze(int maze[][]) {
        int sol[][] = new int[N][N];

        if (!solveMazeUtil(maze, 0, 0, sol)) {
            System.out.println("No solution exists");
        } else {
            printSolution(sol);
        }
    }

    public static void main(String args[]) {
        int maze[][] = {
                {1, 0, 0, 0},
                {1, 1, 0, 1},
                {0, 1, 0, 0},
                {1, 1, 1, 1}
        };
        solveMaze(maze);
    }
}
