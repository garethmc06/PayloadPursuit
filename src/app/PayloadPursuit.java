// Assigned Variant: A (student ID B01023520 ends in 0)
package app;

import model.Card;
import model.Rank;
import model.Suit;

public class PayloadPursuit {
    public static void main(String[] args) {
        RuleConfig ruleConfig = RuleConfig.variantA();
        System.out.println("Initial Target: " + ruleConfig.getInitialTarget());
        System.out.println("Overshoot Shift: " + ruleConfig.getOvershootShift());

        int count = 0;
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                Card card = new Card(rank, suit);
                System.out.println(card.toString() + " = " + card.getValue());
                count++;
            }
        }
        System.out.println("Total cards: " + count);

    }
}
