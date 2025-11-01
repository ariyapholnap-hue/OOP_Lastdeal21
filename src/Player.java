

import java.util.*;


public class Player {

    private String name;
    private int hearts;
    private List<Card> hand;
    private boolean stay = false;

    private List<Special_card> specialCards;
    private boolean guarded = false;

    public Player(String name) {
        this.name = name;
        this.hearts = 5;
        this.hand = new ArrayList<>();
        this.specialCards = new ArrayList<>();
    }

    public void addSpecialCard(Special_card card) {
        if (specialCards.size() < 6) {  
            specialCards.add(card);
        }
    }
    
    public void addCard(Card card) {
        hand.add(card);
    }

    public List<Special_card> getSpecialCards() {
        return specialCards;
    }

    public List<Card> getHand() {
        return hand;
    }

    

    public void setGuarded(boolean value) {
        this.guarded = value;
    }

    public boolean isGuarded() {
        return guarded;
    }

    public int getScore() {
        int sum = 0;
        for (Card i : hand) {
            sum += i.getValue();
        }
        return sum;
    }

    public void setHand(List<Card> newHand) {
        this.hand = newHand;
    }

    public void loseHeart(int amount) {
        hearts -= amount;
    }

    public int getHearts() {
        return hearts;
    }

    public String getName() {
        return name;
    }

    public void clearHand() {
        hand.clear();
    }

    public boolean isStay() {
        return stay;
    }

    public void setStay(boolean stay) {
        this.stay = stay;
    }
}
