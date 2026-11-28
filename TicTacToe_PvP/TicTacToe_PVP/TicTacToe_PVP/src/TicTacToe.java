import java.util.Scanner;

public class TicTacToe {
    public static final int X = 1, O = -1, EMPTY = 0;
    private int board[][] = new int[3][3];
    private int player;

    public TicTacToe() { clearBoard(); }

    public void clearBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++) 
                board[i][j] = EMPTY;
        player = X;
    }

    public void putMark(int i, int j) throws IllegalArgumentException {
        if((i<0) || (j<0) || (i>2) || (j>2))
            throw new IllegalArgumentException ("Invalid board position");
        if(board[i][j] != EMPTY)
            throw new IllegalArgumentException("BoardPositionOccupied");
        board[i][j] = player;
        if (isWin(player)) {
            switch (player) {
                case X:
                    System.out.print("X  wins!");
                    break;
            
                case O:
                    System.out.print("O  wins!");
                    break;
            }
        } else {
            player = - player;
        }
        
    }

    public boolean isWin (int p) {
        return ((board[0][0] + board[0][1] + board[0][2] == p*3)  
                || (board[1][0] + board[1][1] + board[1][2] == p*3)
                || (board[2][0] + board[2][1] + board[2][2] == p*3)
                || (board[0][0] + board[1][0] + board[2][0] == p*3)
                || (board[0][1] + board[1][1] + board[2][1] == p*3)
                || (board[0][2] + board[1][2] + board[2][2] == p*3)
                || (board[0][0] + board[1][1] + board[2][2] == p*3)
                || (board[0][2] + board[1][1] + board[2][0] == p*3));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3 ; i++) {
            for (int j = 0; j < 3; j++) {
                switch (board[i][j]) {
                    case X: sb.append("X"); break;
                    case O: sb.append("O"); break;
                    case EMPTY: sb.append(" "); break;
                }
                if (j < 2) sb.append("|");
            }
            if (i < 2) sb.append("\n-----\n");
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        TicTacToe game = new TicTacToe();
        Scanner sc = new Scanner(System.in);
        int row, col;
        while (!(game.isWin(X) || game.isWin(O))) {
            System.out.println(game);
            System.out.println("Player " + (game.player == X ? "X" : "O") + ", enter your move (row and column): ");
            row = sc.nextInt();
            col = sc.nextInt();
            try {
                game.putMark(row, col);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        sc.close();
    }

}



