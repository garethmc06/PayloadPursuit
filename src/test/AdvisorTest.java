package test;

import engine.PayloadAdvisor;
import model.Card;
import model.Deck;

// Level 7 tests: Deck tracks remaining value correctly; Advisor suggestions are sensible and clamped.
public class AdvisorTest {
    public static void main(String[] args) {
        Deck deck = new Deck(1);
        System.out.printf("Full deck average (expect 7.3): %.1f%n", deck.averageCardValue());
        System.out.println("Suggestion for target 38 (expect 5): " + PayloadAdvisor.suggestCards(deck, 38, 26));
        System.out.println("Suggestion for target 500 (expect 26, clamped): " + PayloadAdvisor.suggestCards(deck, 500, 26));

        // Drawn value + remaining value should always equal the full-deck total of 380
        int drawnTotal = 0;
        for (int i = 0; i < 5; i++) {
            Card c = deck.draw();
            drawnTotal += c.getValue();
        }
        double remainingValue = deck.averageCardValue() * deck.cardsRemaining();
        System.out.println("Drawn + remaining (expect 380): " + Math.round(drawnTotal + remainingValue));

        // Empty deck: average is 0 and no crash
        while (deck.cardsRemaining() > 0) {
            deck.draw();
        }
        System.out.println("Empty deck average (expect 0.0): " + deck.averageCardValue());
        System.out.println("Suggestion with empty deck (expect 1): " + PayloadAdvisor.suggestCards(deck, 38, 26));
    }
}