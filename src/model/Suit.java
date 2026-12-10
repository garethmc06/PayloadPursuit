package model;

// There are 4 suits, this determines the symbol used for each suit.
public enum Suit {
    HEARTS("♥"),DIAMONDS("♦"),CLUBS("♣"),SPADES("♠");
    private final String symbol;

    Suit(String symbol) {
        this.symbol = symbol;
    }
    public String getSymbol(){
        return symbol;
    }

}
