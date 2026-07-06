import java.util.Scanner;

public class ConnectFour {

    static final int ROWS = 6;
    static final int COLS = 7;
    static char[][] board = new char[ROWS][COLS];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean playAgain;

        do {
            initializeBoard();
            char currentPlayer = 'X';
            boolean gameWon = false;

            while (true) {
                printBoard();

                int col;
                while (true) {
                    System.out.print("Player " + currentPlayer + ", choose column (0-6): ");
                    col = sc.nextInt();

                    if (col >= 0 && col < COLS) {
                        if (board[0][col] == ' ') {
                            break;
                        } else {
                            System.out.println("Column is full! Try another one.");
                        }
                    } else {
                        System.out.println("Invalid column! Try 0 to 6.");
                    }
                }

                dropPiece(col, currentPlayer);

                if (checkWin(currentPlayer)) {
                    printBoard();
                    System.out.println("🎉 Player " + currentPlayer + " wins!");
                    gameWon = true;
                    break;
                }

                if (isDraw()) {
                    printBoard();
                    System.out.println("🤝 It's a draw!");
                    break;
                }

                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }

            System.out.print("Do you want to play again? (y/n): ");
            playAgain = sc.next().equalsIgnoreCase("y");

        } while (playAgain);

        System.out.println("Thanks for playing!");
        sc.close();
    }

    // Initialize board
    static void initializeBoard() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                board[i][j] = ' ';
            }
        }
    }

    // Print board
    static void printBoard() {
        System.out.println("\n-----------------------------");
        for (int i = 0; i < ROWS; i++) {
            System.out.print("| ");
            for (int j = 0; j < COLS; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
        }
        System.out.println("-----------------------------");
        System.out.println("  0   1   2   3   4   5   6  ");
    }

    // Drop piece in column
    static void dropPiece(int col, char player) {
        for (int i = ROWS - 1; i >= 0; i--) {
            if (board[i][col] == ' ') {
                board[i][col] = player;
                break;
            }
        }
    }

    // Check draw
    static boolean isDraw() {
        for (int j = 0; j < COLS; j++) {
            if (board[0][j] == ' ') {
                return false;
            }
        }
        return true;
    }

    // Check win (horizontal, vertical, diagonal)
    static boolean checkWin(char p) {
        return checkHorizontal(p) ||
               checkVertical(p) ||
               checkDiagonal(p);
    }

    static boolean checkHorizontal(char p) {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS - 3; j++) {
                if (board[i][j] == p &&
                    board[i][j + 1] == p &&
                    board[i][j + 2] == p &&
                    board[i][j + 3] == p) {
                    return true;
                }
            }
        }
        return false;
    }

    static boolean checkVertical(char p) {
        for (int i = 0; i < ROWS - 3; i++) {
            for (int j = 0; j < COLS; j++) {
                if (board[i][j] == p &&
                    board[i + 1][j] == p &&
                    board[i + 2][j] == p &&
                    board[i + 3][j] == p) {
                    return true;
                }
            }
        }
        return false;
    }

    static boolean checkDiagonal(char p) {
        // Down-right
        for (int i = 0; i < ROWS - 3; i++) {
            for (int j = 0; j < COLS - 3; j++) {
                if (board[i][j] == p &&
                    board[i + 1][j + 1] == p &&
                    board[i + 2][j + 2] == p &&
                    board[i + 3][j + 3] == p) {
                    return true;
                }
            }
        }

        // Down-left
        for (int i = 0; i < ROWS - 3; i++) {
            for (int j = 3; j < COLS; j++) {
                if (board[i][j] == p &&
                    board[i + 1][j - 1] == p &&
                    board[i + 2][j - 2] == p &&
                    board[i + 3][j - 3] == p) {
                    return true;
                }
            }
        }

        return false;
    }
}