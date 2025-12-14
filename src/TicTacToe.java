
import java.util.Scanner;
private static final int Rows = 3;

private static final int COLS = 3;

public static char[][] board = new char[3][3];

public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    initBoard();

    System.out.println("Let's play tic tac toe. Initial the board ... ");
    displayBoard();

}

public static void initBoard() {
    for (int r = 0; r < 3; r++)
        for (int c = 0; c < 3; c++)
            board[r][c] = ' ';
}


public static void displayBoard() {
    System.out.println();
    System.out.println("  0  " + board[0][0] + " | " + board[0][1] + " | " + board[0][2]);
    System.out.println("    ---+---+---");
    System.out.println("  1  " + board[1][0] + " | " + board[1][1] + " | " + board[1][2]);
    System.out.println("    ---+---+---");
    System.out.println("  2  " + board[2][0] + " | " + board[2][1] + " | " + board[2][2]);
    System.out.println("     0   1   2 ");
    System.out.println();
}


public static boolean win() {


    for (int c = 0; c < 3; c++) {
        if (board[0][c] == board[1][c] && board[1][c] == board[2][c] && board[0][c] == 'O') {
            System.out.println("player O wins!");
            return true;
        }
        if (board[0][c] == board[1][c] && board[1][c] == board[2][c] && board[0][c] == 'X') {
            System.out.println("player X wins!");
            return true;
        }
    }

    // check from top left to bottom right
    if (board[0][0] == board[1][1] && board[1][1] == board[2][2] && board[0][0] == 'O') {
        System.out.println("player O wins!");
        return true;
    }
    if (board[0][0] == board[1][1] && board[1][1] == board[2][2] && board[0][0] == 'X') {
        System.out.println("player X wins!");
        return true;
    }


    if (board[0][2] == board[1][1] && board[1][1] == board[2][0] && board[0][2] == 'O') {
        System.out.println("player O wins!");
        return true;
    }
    if (board[0][2] == board[1][1] && board[1][1] == board[2][0] && board[0][2] == 'X') {
        System.out.println("player X wins!");
        return true;
    }

    return false;

}


public static class TicTacToe {
    public static void main(String[] args) {




            }

    }





