package test;
import model.Card;
import model.Hand;
import model.Rank;
import model.Suit;

public class HandTest {
    public static void main(String[] args){
        Hand hand = new Hand();
        // Entered non randomised Cards so that they are known for testing purposes.
        hand.addCard(new Card(Rank.FIVE, Suit.SPADES));
        hand.addCard(new Card(Rank.QUEEN, Suit.HEARTS));
        hand.addCard(new Card(Rank.SEVEN, Suit.CLUBS));
        hand.addCard(new Card(Rank.FOUR, Suit.DIAMONDS));
        hand.addCard(new Card(Rank.ACE, Suit.SPADES));

        System.out.println("Card Count: " + hand.getCardCount()); // Expect 5
        System.out.println("Raw Total: " + hand.getRawTotal()); // Expect 37
        System.out.println("Aces Counted: " + hand.countAces()); // Expect 1
        System.out.println("ToString test: " + hand.toString()); // Expect Ace of Spades | 4 of Diamonds | 7 of Clubs | Queen of Hearts | 5 of Clubs
        hand.clear();
        System.out.println("Post Clear");
        System.out.println("Card Count: " + hand.getCardCount()); // Expect 0
        System.out.println("Raw Total: " + hand.getRawTotal()); // Expect 0

    }
}
