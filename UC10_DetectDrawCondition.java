public class UC10_DetectDrawCondition {

    public static boolean isDraw(char[][] board) {

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false; // Empty cell found, not draw
                }
            }
        }

        return true; // No empty cells left
    }

    public static void main(String[] args) {

        char[][] board = {
            {'X', 'O', 'X'},
            {'X', 'O', 'O'},
            {'O', 'X', 'X'}
        };

        if (isDraw(board)) {
            System.out.println("Game is a Draw!");
        } else {
            System.out.println("Moves Still Available.");
        }
    }
}


