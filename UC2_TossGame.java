import java.util.Random;

class Player {
    String name;
    char symbol;

    Player(String name) {
        this.name = name;
    }

    void setSymbol(char symbol) {
        this.symbol = symbol;
    }
}

public class UC2_TossGame {
    public static void main(String[] args) {
        Player player1 = new Player("Player 1");
        Player player2 = new Player("Player 2");

        Random random = new Random();
        int toss = random.nextInt(2); // 0 or 1

        Player currentPlayer;

        if (toss == 0) {
            currentPlayer = player1;
            player1.setSymbol('X');
            player2.setSymbol('O');
        } else {
            currentPlayer = player2;
            player2.setSymbol('X');
            player1.setSymbol('O');
        }

        System.out.println("Toss Completed!");
        System.out.println(currentPlayer.name + " starts first.");
        System.out.println(player1.name + " Symbol: " + player1.symbol);
        System.out.println(player2.name + " Symbol: " + player2.symbol);
    }
}