import java.util.*;


public class SolitaireGame {
    private ArrayList<FaceDownCard> deckOfCards;
    private ArrayList<FaceUpCard> playingfield;
    private int score = 0;
    private static Boolean playingflag = true;
    
    
    public SolitaireGame(){
        deckOfCards = new ArrayList<>();
        playingfield = new ArrayList<>(); 

    }

    public void generateNewDeck(){ //https://coderanch.com/t/628589/java/create-objects-loop
        deckOfCards = new ArrayList<>();
        for (int s = 1; s < 5; s++){
            for (int v = 2; v < 15; v++){ // longitudinal!!!
                deckOfCards.add(new FaceDownCard(s,v));
            }
        }
    }

    public void showDeck(){
        for (int x = 0; x < deckOfCards.size(); x++){
            System.out.println(deckOfCards.get(x));
        }
    }

    public void shuffleDeck() {
        Collections.shuffle(deckOfCards);
    }

    public void Menu() {

    }

    public static void main(String[] args){
        System.out.println("What would you like to do? \nO: Play Original Solitaire \nS: Look at the scoreboard \nQ: Quit ");
        Scanner scan = new Scanner(System.in);
        while (playingflag == true) {
            String pChoice = scan.nextLine();
            switch (pChoice) {
                case "O":
                    
                    break;
                case "S":

                    break;
                case "Q":
                    playingflag = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
        System.out.println("Thanks for playing! Your score has been saved.");
        scan.close();

    }
    
}