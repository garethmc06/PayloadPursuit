package model;
import adt.LinkedBag;
// A player's cards for one round, stored in LinkedBag because the order of the cards does not matter
public class Hand {
    private final LinkedBag<Card> cards;

    public Hand(){
        cards = new LinkedBag<>();

    }

    public void addCard(Card card){
        cards.addNewEntry(card);
    }

    public int getCardCount(){
        return cards.getCurrentSize();
    }

    public int getRawTotal(){
        int total = 0;
        for(Card card: getCards()){
            total+= card.getValue();
        }
        return total;
    }

    public int countAces(){
        int aces = 0;
        for(Card card: getCards()){
            if(card.getRank().isAce()){
                aces++;
            }
        }
        return aces;
    }

    public void clear(){
        cards.clear();
    }

    @Override
    public String toString(){
        String result = "";
        for(Card card: getCards()){
            result += card + " ";
        }
        return result.trim();
    }

    // Helper method created to avoid class cast exception, overall just makes the code a bit cleaner.
    private Card[] getCards(){
        Object[] items = cards.toArray();
        Card[] result = new Card[items.length];
        for(int i = 0; i < items.length; i++){
            result[i] = (Card) items[i];
        }
        return result;
    }


}
