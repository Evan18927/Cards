package cards;

public class PinochleDeck extends Deck {

    public PinochleDeck() {
        super();
        FaceValue[] pinochleValues = {FaceValue.NINE, FaceValue.TEN, FaceValue.JACK, FaceValue.QUEEN, FaceValue.KING, FaceValue.ACE};

        // Add two copies of each card
        for (int copy = 0; copy < 2; copy++) {
            for (Suit s : Suit.values()) {
                for (FaceValue v : pinochleValues) {
                    cards.add(new Card(s, v));
                }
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
