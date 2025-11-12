public class FaceDownCard{
    private final int suit;
    private final int value; //use int (primary datatype) for memory efficiency
    
    public FaceDownCard(int selectedSuit, int selectedValue){
        this.suit = selectedSuit;
        this.value = selectedValue;
    }

    public String getSuit(){
        return switch (suit) {
            case 1 -> "Club";
            case 2 -> "Diamonds";
            case 3 -> "Hearts";
            case 4 -> "Spades";
            default ->   Integer.toString(value);
        };
    }

    public String getValue(){
        return switch (value) {
            case 11 -> "J";
            case 12 -> "Q";
            case 13 -> "K";
            case 14 -> "A";
            default -> Integer.toString(value);
        };
    }

    @Override
    public String toString(){
        return (this.getValue() + this.getSuit());
    }


}