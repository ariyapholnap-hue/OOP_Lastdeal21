

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Player player = new Player("Player");
            Bot bot = new Bot("Bot");
            Deck deck = new Deck();
            GameLogic logic = new GameLogic(player, bot, deck);

            player.addCard(deck.drawCard());
            player.addCard(deck.drawCard());
        
            bot.addCard(deck.drawCard());
            bot.addCard(deck.drawCard());
           

            GameWindow game = new GameWindow(player, bot, logic);

            game.setTitle("Deathless 21");
            game.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            game.setSize(1280, 720);
            game.setLocationRelativeTo(null); // เปิดกลางจอ
            game.setResizable(false); // ไม่ให้ปรับขนาด
            game.setVisible(true);
            game.add(game);
        });
    }
}
