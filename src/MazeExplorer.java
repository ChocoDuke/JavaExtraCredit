import java.util.Scanner;
public class MazeExplorer {
    public static void main(String[] args) {

        int[][] maze = {
                {0, 0, 1, 0, 0},
                {1, 0, 1, 0, 1},
                {0, 0, 0, 0, 1} ,
                {0, 1, 1, 0, 0},
                {0, 0, 0, 0, 2}
        };
        Scanner scanner = new Scanner(System.in);

        int playerRow=0;
        int playerCol = 0 ;
        int moves = 0 ;
        boolean gameOver = false;
        boolean won = false;

        System.out.println("================");
        System.out.println("MAZE EXPLORER");
        System.out.println("==========");

        System.out.println("Welcome to the maze!");
        System.out.println("find the exit(E) to win!") ;

        while (gameOver == false) {
            displayMaze(maze, playerRow, playerCol);
            System.out.println();
            System.out.println("Moves : " + moves);
            System.out.println(" Choose yur direction:");
            System.out.println("up / down  / left /right");
            System.out.println("Type 'hint' for a hint");
            System.out.println("type 'exit' to quit") ;

            System.out.print("Your choice: ");

            String command = scanner.nextLine().toLowerCase();
            int newRow = playerRow ;
            int newCol = playerCol;

            if (command.equals("up")) {
                newRow = playerRow - 1 ;
            } else if (command.equals("down")) {
                newRow = playerRow + 1;
            } else if (command.equals("left")) {
                newCol = playerCol - 1;
            } else if (command.equals("right")) {
                newCol = playerCol + 1 ;
            } else if (command.equals("hint")) {
                showHint(maze, playerRow, playerCol);
                continue;
            } else if (command.equals("exit")) {
                System.out.println("You left the maze.");
                gameOver= true;
                continue ;
            } else {
                System.out.println("Invalid command!") ;
                continue;
            }

            if (isValidMove(maze, newRow, newCol) == false) {
                System.out.println("!You CANNOT move there!");
                continue ;
            }

            playerRow = newRow;
            playerCol =newCol ;
            moves = moves + 1;

            if (maze[playerRow][playerCol] == 2) {
                displayMaze(maze, playerRow, playerCol);
                System.out.println("Congrats !You found the exit!");
                won = true;
                gameOver = true;
            }
        }

        System.out.println();
        System.out.println("== GAME RESULT ==") ;

        if (won == true) {
            System.out.println("You sucessfully completed the maze!");
        } else {
            System.out.println("Game ended");
        }
        System.out.println("Total sucessful moves : " + moves) ;
        scanner.close();
    }

    public static void displayMaze(int[][] maze, int playerRow, int playerCol) {
        System.out.println();
        for (int row = 0; row < maze.length; row++) {
            for (int col = 0; col < maze[row].length; col++) {
                if (row == playerRow && col == playerCol) {
                    System.out.print("P ");
                } else if (maze[row][col] == 1) {
                    System.out.print("# ") ;
                } else if (maze[row][col] == 2) {
                    System.out.print("E ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    }

    public static boolean isValidMove(int[][] maze, int row, int col) {
        if (row < 0 || row >= maze.length) {
            return false;
        }
        if (col < 0 || col >= maze[row].length) {
            return false;
        }
        if (maze[row][col] == 1) {
            return false;
        }
        return true;
    }

    public static void showHint(int[][] maze, int playerRow, int playerCol) {
        System.out.println("Available directions:");
        boolean hasDirection = false ;

        if (isValidMove(maze, playerRow - 1, playerCol)) {
            System.out.println("- UP") ;
            hasDirection = true;
        }
        if (isValidMove(maze, playerRow + 1, playerCol)) {
            System.out.println("- DOWN") ;
            hasDirection = true;
        }
        if (isValidMove(maze, playerRow, playerCol - 1)) {
            System.out.println("- LEFT");
            hasDirection = true;
        }
        if (isValidMove(maze, playerRow, playerCol + 1)) {
            System.out.println("- RIGHT");
            hasDirection = true;
        }
        if (hasDirection == false) {
            System.out.println("No available directions!");
        }
    }
}