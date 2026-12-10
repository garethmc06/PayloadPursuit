package engine;

import model.Deck;


// This is my Level 7 contribution, it suggests how many cards to draw based on the
// average value of cards left in the deck.
// The estimate is that Aces are counted as 11, it may overestimate the average
public class PayloadAdvisor {

    public static int suggestCards(Deck deck, int target, int maxGuess){
        double avg = deck.averageCardValue();
        if(avg == 0){
            return 1;
        }
        int suggestion = (int) Math.round(target / avg);

        if(suggestion < 1){
            suggestion = 1;
        }
        if(suggestion > maxGuess){
            suggestion = maxGuess;
        }
        return suggestion;

    }

}
