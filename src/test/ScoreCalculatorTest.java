package test;

import app.RuleConfig;
import engine.ScoreCalculator;
import model.Card;
import model.Hand;
import model.Rank;
import model.Suit;


// The Score calculator applies the scoring rules: under the target score the gap, over the target
// scores the gap * the penalty multiplier, and an exact hit score the perfect bonus.
// Also decides whether an Ace should be worth 1 or 11
// All of the values come from RuleConfig.
public class ScoreCalculatorTest {
    public static void main(String[] args){
        ScoreCalculator calc = new ScoreCalculator(RuleConfig.variantA());
        System.out.println("Under: Score (30, 38) (expect 8): " + calc.score(30,38));// Expect 8
        System.out.println("Over: Score (41,38) (expect 9): " + calc.score(41,38)); // Expect 9
        System.out.println("Perfect: Score (38,38) (expect -4): " + calc.score(38,38));

        Hand joe = new Hand();
        joe.addCard(new Card(Rank.FIVE, Suit.SPADES));
        joe.addCard(new Card(Rank.TEN, Suit.DIAMONDS));
        joe.addCard(new Card(Rank.QUEEN, Suit.CLUBS));
        joe.addCard(new Card(Rank.THREE, Suit.SPADES));
        joe.addCard(new Card(Rank.ACE, Suit.SPADES));
        int joeTotal = calc.optimiseTotal(joe,38);
        System.out.println("Joe R1 total (expect 39): " + joeTotal);
        System.out.println("Joe R1 Score (expect 3): " + calc.score(joeTotal,38));

        Hand sam = new Hand();
        sam.addCard(new Card(Rank.SIX, Suit.SPADES));
        sam.addCard(new Card(Rank.NINE, Suit.HEARTS));
        sam.addCard(new Card(Rank.SEVEN, Suit.DIAMONDS));
        sam.addCard(new Card(Rank.ACE, Suit.CLUBS));
        sam.addCard(new Card(Rank.EIGHT, Suit.CLUBS));
        sam.addCard(new Card(Rank.TWO, Suit.CLUBS));
        int samTotal = calc.optimiseTotal(sam,38);
        System.out.println("Sam R1 total (expect 33) : " + samTotal);
        System.out.println("Sam R1 score (expect 5): " + calc.score(samTotal,38));

        Hand twoAces = new Hand();
        twoAces.addCard(new Card(Rank.ACE, Suit.HEARTS));
        twoAces.addCard(new Card(Rank.ACE, Suit.SPADES));
        twoAces.addCard(new Card(Rank.KING, Suit.CLUBS));
        int twoAcesTotal = calc.optimiseTotal(twoAces, 38);
        System.out.println("Two Aces total (expect 32): " + twoAcesTotal);
        System.out.println("Two Aces score (expect 6): " + calc.score(twoAcesTotal, 38));

        Hand perfect = new Hand();
        perfect.addCard(new Card(Rank.THREE, Suit.SPADES));
        perfect.addCard(new Card(Rank.JACK, Suit.DIAMONDS));
        perfect.addCard(new Card(Rank.EIGHT, Suit.CLUBS));
        perfect.addCard(new Card(Rank.KING, Suit.CLUBS));
        perfect.addCard(new Card(Rank.ACE, Suit.HEARTS));
        int perfectTotal = calc.optimiseTotal(perfect, 32);
        System.out.println("Ace perfect hit total (expect 32): " + perfectTotal);
        System.out.println("Ace perfect hit score (expect -4): " + calc.score(perfectTotal, 32));

        Hand noAces = new Hand();
        noAces.addCard(new Card(Rank.KING, Suit.HEARTS));
        noAces.addCard(new Card(Rank.QUEEN, Suit.DIAMONDS));
        noAces.addCard(new Card(Rank.NINE, Suit.SPADES));
        int noAcesTotal = calc.optimiseTotal(noAces, 38);
        System.out.println("No Aces total (expect 29): " + noAcesTotal);
        System.out.println("No Aces score (expect 9): " + calc.score(noAcesTotal, 38));


    }

}
