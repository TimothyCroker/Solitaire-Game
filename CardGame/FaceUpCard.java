//import java.util.Random;
//Random rand = new Random();


//Will go into the Cards deck class
public class FaceUpCard extends FaceDownCard{
    private String Type;

    

    public void revealCard(){

    }

    public Boolean unFaced(){
        return True;
    }

    @Override
    public String toString(){
        for (int x = 0; x < deckOfCards.size(); x++){
            System.out.println(Arrays.toString(Card));
        }
    }


}