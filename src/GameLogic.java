

import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class GameLogic {

    private Player player;
    private Bot bot;
    private Deck deck;
    private boolean doubleDamage = false;
    private boolean playerTurn = true;

    public GameLogic(Player player, Bot bot, Deck deck) {
        this.player = player;
        this.bot = bot;
        this.deck = deck;
    }

    //เช็คว่าถึงตาผู้เล่นยัง
    public boolean isPlayerTurn() {
        return playerTurn;
    }


    //methodที่ไว้เช็คคนชนะเมื่อทั้งสองฝ่าย Stay
    public void endTurn() {
        
        if (player.isStay() && bot.isStay()) {
            System.out.println("🏁 Both players stayed! Ending round...");
            String result = checkWinner();
            JOptionPane.showMessageDialog(null, result);
            endRound();
            resetTurn();
            return;
        }

        if(!playerTurn){
            playerTurn = !playerTurn;
        }
        
    }
    //เมื่อเริ่มตาใหม่จะเป็นตาผู้เล่นเสมอ
    public void resetTurn() {
        playerTurn = true; 
    }


    //เมธอด จั่ว
    public void playerDraw() {
        Object drawn = deck.drawAnyCard();

        if (drawn instanceof Card) {
            player.addCard((Card) drawn);
            System.out.println("Player drew card " + ((Card) drawn).getValue());
        } else if (drawn instanceof Special_card) {
            player.addSpecialCard((Special_card) drawn);
            System.out.println("Player got a special card: " + ((Special_card) drawn).getName());
        } else {
            System.out.println("🚫 No card drawn (Deck empty)");
            return;
        }
    }

    //กลไกการเล่นของ บอท
    public void botTurn() {
        
        if (bot.shouldDraw()) {
            Card c = deck.drawCard();

            if (c == null) {
                System.out.println("🚫 No card drawn (Deck empty)");
                return;
            }
            bot.addCard(c);
            System.out.println("? Bot drew " + c.getValue());

            
            if (bot.getScore() > 21) {
                System.out.println("💀 Bot busts!");
                JOptionPane.showMessageDialog(null, "💀 Bot busts! Player wins!");
                if (doubleDamage) {
                bot.loseHeart(2);
                System.out.println("bot heart " + bot.getHearts());
            } else {
                bot.loseHeart(1);
                System.out.println("bot heart " + bot.getHearts());
            }
                endRound();
                return;
            }

            
            bot.setStay(false);
        } 
        else {
            bot.setStay(true);
            System.out.println("? Bot stays with " + bot.getScore());
        }
    }

    public Deck getDeck() {
        return deck;
    }

    public void setDoubleDamage(boolean value) {
        this.doubleDamage = value;
    }

    public void swapHands(Player p1, Player p2) {
        List<Card> temp = new ArrayList<>(p1.getHand());
        p1.setHand(new ArrayList<>(p2.getHand()));
        p2.setHand(temp);
        System.out.println("🔁 Hands swapped!");
    }

    //ตรวจสอบคนชนะ
    public String checkWinner() {
        int playerScore = player.getScore();
        int botScore = bot.getScore();


        if (playerScore > 21) {
            if (doubleDamage) {
                player.loseHeart(2);
                System.out.println("Player heart " + player.getHearts());
            } else {
                player.loseHeart(1);
                System.out.println("Player heart " + player.getHearts());
            }
            return "Player busts!";
        }
        if (botScore > 21) {
            if (doubleDamage) {
                bot.loseHeart(2);
                System.out.println("bot heart " + bot.getHearts());
            } else {
                bot.loseHeart(1);
                System.out.println("bot heart " + bot.getHearts());
            }
            return "Bot busts!";
        }

        
        if (!player.isStay() || !bot.isStay()) {
            return "continue"; 
        }

        
        if (playerScore < botScore) {
            if (doubleDamage) {
                player.loseHeart(2);
                System.out.println("Player heart " + player.getHearts());
            } else {
                player.loseHeart(1);
                System.out.println("Player heart " + player.getHearts());
            }
            return "Bot wins!";
        }
        if (botScore < playerScore) {
            if (doubleDamage) {
                bot.loseHeart(2);
                System.out.println("bot heart " + bot.getHearts());
            } else {
                bot.loseHeart(1);
                System.out.println("bot heart " + bot.getHearts());
            }
            return "Player wins!";
        }
        return "Draw!";
    }

    public void endRound() {
        System.out.println("🔁 Starting new round...");

        
        deck.resetDeckAll(player, bot);

        
        player.clearHand();
        bot.clearHand();

        
        player.setStay(false);
        bot.setStay(false);

        
        if (player.getHearts() <= 0) {
            JOptionPane.showMessageDialog(null, "💀 You lose! Game Over!");
            System.exit(0);
        }
        if (bot.getHearts() <= 0) {
            JOptionPane.showMessageDialog(null, "🏆 You win!");
            System.exit(0);
        }

        
        Card p1 = deck.drawCard();
        Card p2 = deck.drawCard();
        
        Card b1 = deck.drawCard();
        Card b2 = deck.drawCard();

        if (p1 != null) {
            player.addCard(p1);
        }
        if (p2 != null) {
            player.addCard(p2);
        }
        if (b1 != null) {
            bot.addCard(b1);
        }
        if (b2 != null) {
            bot.addCard(b2);
        }

        
        doubleDamage = false;
        playerTurn = true;
        

        System.out.println("✅ New round started!");
    }

}
