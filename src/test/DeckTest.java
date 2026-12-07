package test;
import model.Card;
import model.Deck;
import model.Rank;
import model.Suit;

public class DeckTest {
    public static void main(String[] args) {
        // Testing the Deck Implementation
        Deck testDeck = new Deck(1);
        System.out.println(("Cards Remaining: " + testDeck.cardsRemaining()));
        System.out.println("Drawing one card: " + testDeck.draw());
        System.out.println("Cards Remaining: " + testDeck.cardsRemaining());
        System.out.println("Resetting deck...");
        testDeck.reset();
        System.out.println("Cards Remaining: " + testDeck.cardsRemaining());
        System.out.println("Drawing all cards:");
        boolean[] seen = new boolean[52];
        boolean duplicate = false;
        for (int i = 0; i < 52; i++) {
            Card card = testDeck.draw();
            System.out.println(card);

            int id = card.getSuit().ordinal() * 13 + card.getRank().ordinal();
            if (seen[id]) {
                duplicate = true;
            }
            seen[id] = true;
        }
        System.out.println("No duplicates: " + (duplicate ? "FAIL" : "PASS"));
        System.out.println("Cards Remaining: " + testDeck.cardsRemaining());
        System.out.println("Drawing from empty deck (should throw exception):");
        try {
            testDeck.draw();
            System.out.println("Draw from empty deck did not throw exception (unexpected)");
        } catch (IllegalStateException e) {
            System.out.println("Caught expected exception: " + e.getMessage());
        }
        System.out.println("Resetting deck: ");
        testDeck.reset();
        System.out.println("Cards Remaining: " + testDeck.cardsRemaining());
        Deck testDeck2 = new Deck(42);
        Deck testDeck3 = new Deck(42);
        System.out.println("Drawing 5 cards from each deck ");
        for (int i = 0; i < 5; i++) {
            System.out.println("Deck 2: " + testDeck2.draw() + " | Deck 3: " + testDeck3.draw());
        } // Expected: The same cards should be drawn from both decks since they were initialized with the same seed.
        System.out.println("Checking first card across seeds 1 - 10 (Ace of Spades bug regression: ");
        int aceOfSpadesCount = 0;
        for (int seed = 1; seed <= 10; seed++) {
            Card first = new Deck(seed).draw();
            System.out.println("Seed " + seed + ": " + first);
            if (first.getRank() == Rank.ACE && first.getSuit() == Suit.SPADES) {
                aceOfSpadesCount++;
            }
        }
        System.out.println("Ace of Spades no always first: " + (aceOfSpadesCount < 10 ? "PASS" : "FAIL"));
    }
}
