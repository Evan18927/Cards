package cards;

public class DeckDriver {

    public static void main(String[] args) {
        // Test Standard Deck
        System.out.println("=== STANDARD DECK ===");
        StandardDeck deck = new StandardDeck();
        System.out.println("Size: " + deck.size());

        System.out.println("\nTop 3 cards:");
        for (int i = 0; i < 3; i++) {
            System.out.println(deck.deal());
        }

        System.out.println("\nShuffling...");
        deck.shuffle();
        System.out.println("Top card after shuffle: " + deck.turnOver());

        // Test Pinochle Deck
        System.out.println("\n=== PINOCHLE DECK ===");
        PinochleDeck pinochle = new PinochleDeck();
        System.out.println("Size: " + pinochle.size());

        System.out.println("\nFirst 5 cards:");
        for (int i = 0; i < 5; i++) {
            System.out.println(pinochle.deal());
        }
    }
}

