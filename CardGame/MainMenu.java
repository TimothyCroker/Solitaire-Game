import java.util.Scanner;

public class MainMenu {
    private static Boolean playingflag = true;
    public static void main(String[] args){
        
        System.out.println("What would you like to do? \nO: Play Original Solitaire \nT: Play Timed Solitaire \nS: Look at the scoreboard \nQ: Quit ");
        Scanner scan = new Scanner(System.in);
        while (playingflag == true) {
            String pChoice = scan.nextLine();
            switch (pChoice) {
                case "O":

                    break;
                case "S":
                    System.out.println("");
                    break;
                case "Q":
                    playingflag = false;
                default:
                    System.out.println("Invalid option.");
            }
        }
        int ScoreReceived = SolitaireGame();

    }

    

    
}