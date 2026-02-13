package cards;
import java.util.ArrayList;
public abstract class Deck {
    protected ArrayList<Card> cards;

    public Deck() {
        cards = new ArrayList<>();
    }

    public void cut(int index) {
        ArrayList<Card> top = new ArrayList<>();
        for (int i = 0; i < index; i++) {
            top.add(cards.get(i));
        }
        for (int i = 0; i < index; i++) {
            cards.remove(0);
        }
        cards.addAll(top);
    }

    public Card deal() {
        if (cards.isEmpty()) {
            return null;
        }
        return cards.remove(0);
    }

    public abstract void newOrder();

    public Card search(Card card) {
        for (Card c : cards) {
            if (c.getSuit() == card.getSuit() && c.getValue() == card.getValue()) {
                return c;
            }
        }
        return null;
    }

    public void shuffle() {
        ArrayList<Card> shuffled = new ArrayList<>();
        while (!cards.isEmpty()) {
            int random = (int)(Math.random() * cards.size());
            shuffled.add(cards.remove(random));
        }
        cards = shuffled;
    }

    public int size() {
        return cards.size();
    }

    public Card turnOver() {
        if (cards.isEmpty()) {
            return null;
        }
        return cards.get(0);
    }
}

