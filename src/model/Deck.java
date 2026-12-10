package model;
import adt.ArrayStack;
import java.util.Random;
/**
 * Creates a new deck of cards and shuffles it.
 * The deck is represented as an ArrayStack of Card objects.
 * The shuffle is done using the Fisher-Yates algorithm.
 */
public class Deck {
    private static final int DECK_SIZE = 52;
    private ArrayStack<Card> cards;
    private final Random random;
    private int remainingValue;  // Payload Advisor


    // Normal Deck:Different shuffle every game
    public Deck(){
        random = new Random();
        reset();
    }

    /**
     * Creates a new deck of cards and shuffles it using a specific
     * seed for the random number generator. This allows for reproducible
     * shuffling, which can be useful for testing or debugging.
     * @param seed The seed for the random number generator used in shuffling the deck.
     */
    public Deck(long seed){
        random = new Random(seed);
        reset();
    }

    /**
     * Resets the deck to a full, shuffled state.
     * This method creates a new array of Card objects, fills it with
     * all possible combinations of Rank and Suit, shuffles the array,
     * and then pushes each Card onto the ArrayStack representing the deck.
     * Its called every round because the spec says to restock and reshuffle;
     */
    public void reset(){
        Card[] temp = new Card[DECK_SIZE];
        int index = 0;
        remainingValue = 0;
        for(Suit suit: Suit.values()){
            for(Rank rank : Rank.values()){
                temp[index] = new Card(rank, suit);
                remainingValue += temp[index].getValue();
                index++;
            }
        }
        shuffle(temp);
        cards = new ArrayStack<>(DECK_SIZE);
        for(Card card: temp){
            cards.push(card);
        }

    }

    /**
     * Shuffles an array of Card objects using the Fisher-Yates algorithm.
     * This method iterates over the array from the last element to the second,
     * swapping each element with a randomly chosen element that comes before it
     * (including itself). This ensures that each permutation of the array is equally likely.
     * It counts down as the top card must be shuffled too. This fixed the ace of spade bug.
     * @param array The array of Card objects to be shuffled.
     */
    private void shuffle(Card[] array){
        for(int i = array.length -1; i > 0; i--){
            int j = random.nextInt(i+1);
            Card temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
    }

    public Card draw(){
        Card card = cards.pop();
        remainingValue -= card.getValue();
        return card; // Do not check for empty deck here as the IllegalStateException fires automatically.
    }

    /**
     * Returns the number of cards remaining in the deck.
     * This method returns the size of the ArrayStack representing the deck.
     * @return The number of cards remaining in the deck.
     */
    public int cardsRemaining(){
        return cards.size();
    }

    // Class used to calculate the average for Payload advisor
    public double averageCardValue(){
       if(cardsRemaining() == 0){
           return 0;
       }else{
           return (double) remainingValue/cardsRemaining();
       }

    }


}
