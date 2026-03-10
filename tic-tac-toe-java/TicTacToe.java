import java.util.Scanner;

public class TicTacToe {

    static char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
    };

    static char currentPlayer = 'X';

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean gameOver = false;

        while (!gameOver) {

            printBoard();

            System.out.println("Player " + currentPlayer + " turn.");
            System.out.print("Enter row (0-2): ");
            int row = scanner.nextInt();

            System.out.print("Enter column (0-2): ");
            int col = scanner.nextInt();

            if (isValidMove(row, col)) {

                board[row][col] = currentPlayer;

                if (checkWinner()) {

                    printBoard();
                    System.out.println("Player " + currentPlayer + " wins!");
                    gameOver = true;

                } else if (isBoardFull()) {

                    printBoard();
                    System.out.println("Game is a draw!");
                    gameOver = true;

                } else {

                    switchPlayer();
                }

            } else {

                System.out.println("Invalid move. Try again.");
            }
        }

        scanner.close();
    }

    public static void printBoard() {

        System.out.println("-------------");

        for (int i = 0; i < 3; i++) {

            System.out.print("| ");

            for (int j = 0; j < 3; j++) {

                System.out.print(board[i][j] + " | ");
            }

            System.out.println();
            System.out.println("-------------");
        }
    }

    public static boolean isValidMove(int row, int col) {

        if (row >= 0 && row < 3 && col >= 0 && col < 3) {

            if (board[row][col] == ' ') {

                return true;
            }
        }

        return false;
    }

    public static void switchPlayer() {

        if (currentPlayer == 'X') {

            currentPlayer = 'O';

        } else {

            currentPlayer = 'X';
        }
    }

    public static boolean isBoardFull() {

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                if (board[i][j] == ' ') {

                    return false;
                }
            }
        }

        return true;
    }

    public static boolean checkWinner() {

        // rows
        for (int i = 0; i < 3; i++) {

            if (board[i][0] == currentPlayer &&
                board[i][1] == currentPlayer &&
                board[i][2] == currentPlayer) {

                return true;
            }
        }

        // columns
        for (int i = 0; i < 3; i++) {

            if (board[0][i] == currentPlayer &&
                board[1][i] == currentPlayer &&
                board[2][i] == currentPlayer) {

                return true;
            }
        }

        // diagonals
        if (board[0][0] == currentPlayer &&
            board[1][1] == currentPlayer &&
            board[2][2] == currentPlayer) {

            return true;
        }

        if (board[0][2] == currentPlayer &&
            board[1][1] == currentPlayer &&
            board[2][0] == currentPlayer) {

            return true;
        }

        return false;
    }
}


