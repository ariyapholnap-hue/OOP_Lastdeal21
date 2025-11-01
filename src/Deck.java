

import java.util.*;

public class Deck {

    private List<Card> cards;
    private Random rand;

    public Deck() {
        rand = new Random();
        cards = new ArrayList<>();
        resetDeck();
    }

    public void resetDeck() {
        cards.clear();
        for (int i = 1; i <= 11; i++) {
            cards.add(new Card(i));
        }
        Collections.shuffle(cards, rand);
    }

    public Card drawCard() {
        if (cards.isEmpty()) {
            System.out.println("⚠️ Deck is empty. Resetting new deck...");
            resetDeck();
        }

        if (cards.isEmpty()) {
            System.out.println("❌ Deck reset failed — still empty!");
            return null;
        }

        int index = rand.nextInt(cards.size());
        return cards.remove(index);
    }

    public void resetDeckAll(Player player, Bot bot) {
        cards.clear();

        cards.addAll(player.getHand());
        cards.addAll(bot.getHand());

        for (int i = 1; i <= 11; i++) {
            int val = i;
            boolean exists = cards.stream().anyMatch(c -> c.getValue() == val);
            if (!exists) {
                cards.add(new Card(i));
            }
        }

        Collections.shuffle(cards, rand);
        System.out.println("♻️ Deck fully reset with all cards");
    }

    public Object drawAnyCard() {
        int chance = rand.nextInt(100);
        if (chance <= 10) {
            String[] names = {"FORCE DRAW", "GUARDIAN HEART", "SWAP", "DOUBLE", "RETURN"};
            String name = names[rand.nextInt(names.length)];
            return new Special_card(name);
        } else {
            return drawCard();
        }
    }

    public boolean isEmpty() {
        return cards.isEmpty();
    }
}
