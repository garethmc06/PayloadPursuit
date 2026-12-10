package model;

// There are the 13 card ranks, they display the label and the game values such as all
// face cards worth 10 and ace worth 11; The Ace 1-11 choice is made in Score Calculator
public enum Rank {
    TWO(2, "2"), THREE(3, "3"), FOUR(4, "4"), FIVE(5, "5"), SIX(6, "6"), SEVEN(7, "7"), EIGHT(8, "8"), NINE(9, "9"), TEN(10, "10"),
    JACK(10, "J"), QUEEN(10, "Q"), KING(10, "K"), ACE(11, "A");
    private final int value;
    private final String label;

    Rank(int value, String symbol) {
        this.value = value;
        this.label = symbol;
    }

    public int getValue() {
        return value;
    }

    public String getLabel() {
        return label;
    }

    public boolean isAce() {
        return this == ACE;
    }


}
