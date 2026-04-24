import java.util.Scanner;



public class TicTacToe
{
    // Global variables (REQUIRED)
    private static final int ROW = 3;
    private static final int COL = 3;
    private static String[][] board = new String[ROW][COL];

    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        boolean playAgain;

        do
        {
            clearBoard(); // reset board
            String player = "X";
            boolean done = false;

            while(!done)
            {
                display(); // show board

                int row, col;

                // get valid move
                do
                {
                    row = SafeInput.getRangedInt(in, player + " enter row (1-3)", 1, 3) - 1;
                    col = SafeInput.getRangedInt(in, player + " enter col (1-3)", 1, 3) - 1;

                    if(!isValidMove(row, col))
                    {
                        System.out.println("Invalid move! That spot is taken.");
                    }

                } while(!isValidMove(row, col));

                // place move
                board[row][col] = player;

                // check win
                if(isWin(player))
                {
                    display();
                    System.out.println(player + " wins!");
                    done = true;
                }
                // check tie
                else if(isTie())
                {
                    display();
                    System.out.println("It's a tie!");
                    done = true;
                }
                else
                {
                    // switch player
                    player = player.equals("X") ? "O" : "X";
                }
            }

            playAgain = SafeInput.getYNConfirm(in, "Play again?");

        } while(playAgain);
    }

    // ================= HELPER METHODS =================

    // clears board
    private static void clearBoard()
    {
        for(int r = 0; r < ROW; r++)
        {
            for(int c = 0; c < COL; c++)
            {
                board[r][c] = " ";
            }
        }
    }

    // displays board
    private static void display()
    {
        System.out.println("\n-------------");
        for(int r = 0; r < ROW; r++)
        {
            for(int c = 0; c < COL; c++)
            {
                System.out.print("| " + board[r][c] + " ");
            }
            System.out.println("|");
            System.out.println("-------------");
        }
    }

    // checks if move is valid
    private static boolean isValidMove(int row, int col)
    {
        return board[row][col].equals(" ");
    }

    // checks overall win
    private static boolean isWin(String player)
    {
        return isRowWin(player) || isColWin(player) || isDiagonalWin(player);
    }

    // row win
    private static boolean isRowWin(String player)
    {
        for(int r = 0; r < ROW; r++)
        {
            if(board[r][0].equals(player) &&
                    board[r][1].equals(player) &&
                    board[r][2].equals(player))
                return true;
        }
        return false;
    }

    // column win
    private static boolean isColWin(String player)
    {
        for(int c = 0; c < COL; c++)
        {
            if(board[0][c].equals(player) &&
                    board[1][c].equals(player) &&
                    board[2][c].equals(player))
                return true;
        }
        return false;
    }

    // diagonal win
    private static boolean isDiagonalWin(String player)
    {
        return (board[0][0].equals(player) &&
                board[1][1].equals(player) &&
                board[2][2].equals(player)) ||

                (board[0][2].equals(player) &&
                        board[1][1].equals(player) &&
                        board[2][0].equals(player));
    }

    // tie check
    private static boolean isTie()
    {
        for(int r = 0; r < ROW; r++)
        {
            for(int c = 0; c < COL; c++)
            {
                if(board[r][c].equals(" "))
                    return false;
            }
        }
        return true;
    }
}