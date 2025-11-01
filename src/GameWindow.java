

import java.awt.*;
import javax.swing.*;


public class GameWindow extends JFrame {

    
    private JLabel backgroundLabel;
    private JButton drawButton;     
    private JButton stayButton;     
    private JButton arrowButton;    
    private JButton closeButton;    

    private JPanel specialPanel;    
    private JLabel playerHeartsLabel;
    private JLabel botHeartsLabel;

    
    private GameLogic gameLogic;
    private Player player;
    private Bot bot;
    private Deck deck;

    private volatile boolean roundActive = true;

    
    public GameWindow(Player player, Bot bot, GameLogic gameLogic) {
        this.player = player;
        this.bot = bot;
        this.gameLogic = gameLogic;

        setTitle("Deathless 21");
        setSize(1280, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);

        
        playerHeartsLabel = new JLabel("♥♥♥♥♥");
        playerHeartsLabel.setForeground(Color.RED);
        playerHeartsLabel.setFont(new Font("Arial", Font.BOLD, 22));
        playerHeartsLabel.setBounds(50, 600, 300, 30);
        add(playerHeartsLabel);

        
        botHeartsLabel = new JLabel("♥♥♥♥♥");
        botHeartsLabel.setForeground(Color.RED);
        botHeartsLabel.setFont(new Font("Arial", Font.BOLD, 22));
        botHeartsLabel.setBounds(50, 30, 300, 30);
        add(botHeartsLabel);

        
        drawButton = new JButton("DRAW");
        drawButton.setBounds(500, 600, 120, 40);
        drawButton.setBackground(new Color(0, 180, 255));
        drawButton.setForeground(Color.WHITE);
        drawButton.setFont(new Font("Arial", Font.BOLD, 16));
        drawButton.setFocusPainted(false);
        add(drawButton);


        stayButton = new JButton("STAY");
        stayButton.setBounds(640, 600, 120, 40);
        stayButton.setBackground(new Color(255, 70, 70));
        stayButton.setForeground(Color.WHITE);
        stayButton.setFont(new Font("Arial", Font.BOLD, 16));
        stayButton.setFocusPainted(false);
        add(stayButton);

        ImageIcon Deckimage = new ImageIcon("C:\\Users\\Ariya\\.vscode\\Program\\Game_OOP\\assets\\18.png");
        Image newDeckimage = Deckimage.getImage().getScaledInstance(127, 250, Image.SCALE_SMOOTH);
        JLabel Deckimage2 = new JLabel(new ImageIcon(newDeckimage));
        Deckimage2.setBounds(200, 200, 163, 288);
        add(Deckimage2);

        
        arrowButton = new JButton(">");
        arrowButton.setBounds(1200, 320, 50, 50);
        arrowButton.setFont(new Font("Arial", Font.BOLD, 20));
        add(arrowButton);

        
        closeButton = new JButton("X");
        closeButton.setBounds(250, 10, 50, 40);

        
        specialPanel = new JPanel();
        specialPanel.setLayout(null);
        specialPanel.setBounds(950, 100, 300, 500);
        specialPanel.setBackground(new Color(0, 0, 0, 160)); 
        specialPanel.add(closeButton);
        specialPanel.setVisible(false);
        add(specialPanel);

        
        addButtonListeners();

        ImageIcon bg = new ImageIcon("C:\\Users\\Ariya\\.vscode\\Program\\Game_OOP\\assets\\Background.png");
        backgroundLabel = new JLabel(bg);
        backgroundLabel.setBounds(0, 0, 1280, 720);
        add(backgroundLabel);
    }

    private void updateUIState() {
        playerHeartsLabel.setText("♥".repeat(player.getHearts()));
        botHeartsLabel.setText("♥".repeat(bot.getHearts()));

        repaint(); 
    }

    private void updateSpecialPanel() {
        specialPanel.removeAll();

        int y = 60;
        for (Special_card card : player.getSpecialCards()) {
            JButton cardBtn = new JButton(card.getName());
            cardBtn.setBounds(50, y, 200, 40);
            y += 60;

            
            cardBtn.addActionListener(e -> {
                card.activate(player, bot, gameLogic);
                player.getSpecialCards().remove(card);
                updateSpecialPanel();
                updateUIState();
            });

            specialPanel.add(cardBtn);
        }

        closeButton.setBounds(250, 10, 50, 40);
        specialPanel.add(closeButton);

        specialPanel.revalidate();
        specialPanel.repaint();
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        
        int x = 400;
        for (Card c : player.getHand()) {
            g.setColor(Color.WHITE);
            g.fillRoundRect(x, 500, 60, 80, 10, 10); 
            g.setColor(Color.BLACK);
            g.drawRoundRect(x, 500, 60, 80, 10, 10); 
            g.drawString(String.valueOf(c.getValue()), x + 25, 550); 
            x += 70;
        }

        
        x = 400;
        if (!bot.getHand().isEmpty()) {
            Card first = bot.getHand().get(0);

            g.setColor(Color.GRAY);
            g.fillRoundRect(x, 100, 60, 80, 10, 10);
            g.setColor(Color.WHITE);
            g.drawRoundRect(x, 100, 60, 80, 10, 10);
            g.drawString(String.valueOf(first.getValue()), x + 25, 150);
        }

        
        int hiddenX = 470;
        for (int i = 1; i < bot.getHand().size(); i++) {
            g.setColor(Color.DARK_GRAY);
            g.fillRoundRect(hiddenX, 100, 60, 80, 10, 10);
            g.setColor(Color.LIGHT_GRAY);
            g.drawRoundRect(hiddenX, 100, 60, 80, 10, 10);
            hiddenX += 20;
        }
    }

    
    private void addButtonListeners() {

        drawButton.addActionListener(e -> {
            if (!gameLogic.isPlayerTurn()) {
                return; 

            }
            gameLogic.playerDraw();
            updateUIState();

            
            gameLogic.endTurn();
            botAutoPlay();
        });

        
        stayButton.addActionListener(e -> {
            if (!gameLogic.isPlayerTurn()) {
                return;
            }
            System.out.println("Player Stay with :" + player.getScore());
            player.setStay(true);
            gameLogic.endTurn();
            botAutoPlay();
        });

        
        arrowButton.addActionListener(e -> {
            specialPanel.setVisible(true);
            arrowButton.setVisible(false);
            updateSpecialPanel();
        });

        
        closeButton.addActionListener(e -> {
            specialPanel.setVisible(false);
            arrowButton.setVisible(true);
        });

    }

    private void botAutoPlay() {
        new Thread(() -> {
            System.out.println("bot play");
            if (!roundActive) {
                return;
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }

            if (!roundActive) {
                return;
            }

            gameLogic.botTurn();

            SwingUtilities.invokeLater(() -> updateUIState());

            String result = gameLogic.checkWinner();
            if (result.contains("wins") || result.contains("busts")) {
                roundActive = false; 
                SwingUtilities.invokeLater(this::updateUIState);
                JOptionPane.showMessageDialog(this, result);
                gameLogic.endRound();
                gameLogic.resetTurn();

                SwingUtilities.invokeLater(() -> {
                    updateUIState();
                    repaint();
                });

                roundActive = true; 

                SwingUtilities.invokeLater(() -> {
                    updateUIState();
                    repaint();
                });

                roundActive = true;
            } else {
                gameLogic.endTurn();
            }
        }).start();
    }

}
