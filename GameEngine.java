import java.util.LinkedList;
import java.util.Queue;

enum GameStatus {
    NOT_STARTED,
    IN_PROGRESS,
    FINISHED
}

public class GameEngine {
        private Player winner;
        private Dice dice;
        private GameStatus status; 
        Queue<Player> players;
        private Board board;
    
        GameEngine(Builder builder)
        {
            this.board = builder.board;
            this.dice = builder.dice;
            this.status = GameStatus.NOT_STARTED; 
            players= new LinkedList<>();

        }
        public void play()
        {
            if(players.size()<2)
            {
                System.out.println("No players to play the game");
                return;
            }
            
            status=GameStatus.IN_PROGRESS;
       
            while(status==GameStatus.IN_PROGRESS)
            {
                Player currentPlayer=players.poll();
                takeTurn(currentPlayer);
                
            }
        }

        public void takeTurn(Player player)
        {
            int diceRoll = dice.roll();
            System.out.println(player.getName() + " rolled a " + diceRoll);
            int currentPosition = player.getPosition();
            int newPosition = currentPosition + diceRoll;
           
            if(newPosition == board.getSize())
            {
                winner = player;
                status = GameStatus.FINISHED;
                System.out.println(player.getName() + " wins the game!");
            }
            else
            {
                players.offer(player); 
            }
            if(diceRoll == 6)
            {
                System.out.println(player.getName() + " rolled a 6 and gets an extra turn!");
                takeTurn(player); 
            }
        }
         
        public class Builder
        {
            private Board board;
            private Dice dice;

            public Builder setBoard(Board board) {
                this.board = board;
                return this;
            }

            public Builder setDice(Dice dice) {
                this.dice = dice;
                return this;
            }

            public GameEngine build() {
                return new GameEngine(this);
            }
        }



    

   
}