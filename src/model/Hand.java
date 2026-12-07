package model;
import adt.LinkedBag;
// A player's cards for one round, stored in LinkedBAg because the order of the cards does not matter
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
        for(Object item: cards.toArray()){ // Had to first create an object item then cast the item to card to avoid class cast exception
            Card card = (Card) item;
            total+=card.getValue();
        }
        return total;
    }

    public int countAces(){
        int aces = 0;
        for(Object item: cards.toArray()){
            Card card = (Card) item;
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
        for(Object item : cards.toArray()){
            Card card = (Card) item;
            result += card + " ";
        }
        return result.trim();
    }


}
