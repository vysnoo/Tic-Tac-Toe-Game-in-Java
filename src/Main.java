import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        char board[][] = new char[3][3];
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                board[i][j] = ' ';
            }
        }
        char player = 'X';
        boolean gameOver = false;
        Scanner sc = new Scanner(System.in);

        while (!gameOver) {
            printBoard(board);
            System.out.println("Player " + player + " Enter row and col (0-2): ");
            int row = sc.nextInt();
            int col = sc.nextInt();

            // Bounds check
            if (row < 0 || row > 2 || col < 0 || col > 2) {
                System.out.println("Invalid position. Enter values between 0 and 2.");
                continue;
            }

            if (board[row][col] == ' ') {
                board[row][col] = player;

                if (haveWon(board, player)) {
                    printBoard(board);
                    System.out.println("Player " + player + " has won!");
                    break;
                }

                if (isBoardFull(board)) {
                    printBoard(board);
                    System.out.println("It's a draw!");
                    break;
                }

                player = (player == 'X') ? 'O' : 'X';

            } else {
                System.out.println("Cell already occupied. Try again.");
            }
        }
    }

    private static boolean haveWon(char[][] board, char player) {
        // rows
        for (int row = 0; row < 3; row++) {
            if (board[row][0] == player && board[row][1] == player && board[row][2] == player) {
                return true;
            }
        }

        // columns
        for (int col = 0; col < 3; col++) {
            if (board[0][col] == player && board[1][col] == player && board[2][col] == player) {
                return true;
            }
        }

        // diagonals
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
            return true;
        }

        if (board[2][0] == player && board[1][1] == player && board[0][2] == player) {
            return true;
        }

        return false;
    }

    private static boolean isBoardFull(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    private static void printBoard(char[][] board) {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
        }
        System.out.println();
    }


}
