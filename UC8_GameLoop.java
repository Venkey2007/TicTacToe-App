public class UC8_GameLoop {

    public static void main(String[] args) {

        boolean gameOver = false;
        char currentPlayer = 'X';
        int turnCount = 0;

        while (!gameOver) {

            System.out.println("Current Turn: Player " + currentPlayer);

            // Simulated move placed
            turnCount++;

            // Example win/draw conditions
            if (turnCount == 5) {
                System.out.println("Player " + currentPlayer + " Wins!");
                gameOver = true;
            }
            else if (turnCount == 9) {
                System.out.println("Game Draw!");
                gameOver = true;
            }
            else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }

        System.out.println("Game Over");
    }
}


