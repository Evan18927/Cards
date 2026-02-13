package cards;

public class StandardDeck extends Deck {


    public StandardDeck() {
        super();
        for (Suit s : Suit.values()) {
            for (FaceValue v : FaceValue.values()) {
                cards.add(new Card(s, v));
            }
        }
    }

    public void newOrder() {
        // Simple bubble sort by face value
        for (int i = 0; i < cards.size(); i++) {
            for (int j = 0; j < cards.size() - 1; j++) {
                if (cards.get(j).getValue().ordinal() > cards.get(j + 1).getValue().ordinal()) {
                    Card temp = cards.get(j);
                    cards.set(j, cards.get(j + 1));
                    cards.set(j + 1, temp);
                }
            }
        }
    }
}


