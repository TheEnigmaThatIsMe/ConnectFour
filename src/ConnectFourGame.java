import java.util.Scanner;

public class ConnectFourGame {

    private static final int COLUMNS = 7;
    private static final int ROWS = 6;
    private static final char EMPTY = ' ';
    private static final char RED = 'R';
    private static final char BLACK = 'B';

    private final char[][] board = new char[ROWS][COLUMNS];

    public ConnectFourGame() {
        initializeGame();
        playGame();
    }

    public void initializeGame() {
        for(int i = 0; i < ROWS; i++) {
            for(int j = 0; j < COLUMNS; j++) {
                board[i][j] = EMPTY;
            }
        }
    }

    public void playGame() {
        Scanner in = new Scanner(System.in);

        int turn = 1;
        char player = RED;
        boolean winner = false;

        //play a turn
        while (!winner && turn <= 42) {
            boolean validPlay;
            int play;
            do {
                display(board);

                System.out.print("Player " + player + ", choose a column: ");
                play = in.nextInt();

                //validate play
                validPlay = validate(play, board);

            } while (!validPlay);

            placePiece(player, play);

            //determine if there is a winner
            winner = isWinner(player, board);

            //switch players
            if (player == RED) {
                player = BLACK;
            } else {
                player = RED;
            }

            turn++;
        }

        display(board);

        if (winner) {
            if (player == RED) {
                System.out.println("Black won");
            } else {
                System.out.println("Red won");
            }
        } else {
            System.out.println("Tie game");
        }
    }

    private void placePiece(char player, int col) {
        for (int row = board.length-1; row >= 0; row--){
            if(board[row][col] == ' '){
                board[row][col] = player;
                break;
            }
        }
    }

    private boolean isWinner(char player, char[][] board) {
        //check for 4 across
        for(int row = 0; row < board.length; row++){
            for (int col = 0;col < board[0].length - 3;col++){
                if (board[row][col] == player   &&
                        board[row][col+1] == player &&
                        board[row][col+2] == player &&
                        board[row][col+3] == player){
                    return true;
                }
            }
        }
        //check for 4 up and down
        for(int row = 0; row < board.length - 3; row++) {
            for(int col = 0; col < board[0].length; col++) {
                if (board[row][col] == player   &&
                        board[row+1][col] == player &&
                        board[row+2][col] == player &&
                        board[row+3][col] == player) {
                    return true;
                }
            }
        }
        //check upward diagonal
        for(int row = 3; row < board.length; row++) {
            for(int col = 0; col < board[0].length - 3; col++) {
                if (board[row][col] == player   &&
                        board[row-1][col+1] == player &&
                        board[row-2][col+2] == player &&
                        board[row-3][col+3] == player) {
                    return true;
                }
            }
        }
        //check downward diagonal
        for(int row = 0; row < board.length - 3; row++) {
            for(int col = 0; col < board[0].length - 3; col++) {
                if (board[row][col] == player   &&
                        board[row+1][col+1] == player &&
                        board[row+2][col+2] == player &&
                        board[row+3][col+3] == player) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean validate(int column, char[][] board){
        //valid column?
        if (column < 0 || column > board[0].length) {
            return false;
        }

        // full column?
        return board[0][column] == EMPTY;
    }

    private boolean isBoardFull() {
        // Check the top row (0) if there are any empty spots
        for(int col = 0; col < COLUMNS; col++) {
            if(isEmpty(board, 0, col)) {
                return false;
            }
        }

        return true;
    }

    private boolean isEmpty(char[][] board, int row, int col) {
        return board[row][col] == EMPTY;
    }

    public static void display(char[][] board){
        System.out.println(" 0 1 2 3 4 5 6");
        System.out.println("---------------");
        for (char[] chars : board) {
            System.out.print("|");
            for (int col = 0; col < board[0].length; col++) {
                System.out.print(chars[col]);
                System.out.print("|");
            }
            System.out.println();
            System.out.println("---------------");
        }
        System.out.println(" 0 1 2 3 4 5 6");
        System.out.println();
    }
}
