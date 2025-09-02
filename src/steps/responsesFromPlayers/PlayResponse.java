package steps.responsesFromPlayers;
import java.util.ArrayList;

import core.GameContext;
import core.StepInterface;
import network.GameIO;
import core.PlayedCard;
public class PlayResponse implements StepInterface {
    @Override
    public void execute(GameContext ctx, GameIO io) {
        for (int i = 0; i < ctx.getAmountOfRealPlayers(); i++) {
            try {
                if (!ctx.getPlayerInfos().get(i).isJudge()) {
                    String response = io.receiveMessageFromClient(i);
                    System.out.println("Received response to play: " + response);

                    int chosenAppleIndex = Integer.parseInt(response);
                    String chosenApple = ctx.getPlayerInfos().get(i).getHand().get(chosenAppleIndex);

                    // Create a PlayedApple instance with the chosen apple
                    PlayedCard playedApple = new PlayedCard(i, chosenApple);
                    ArrayList<PlayedCard> playedApples = ctx.getPlayedApples();
                    playedApples.add(playedApple);

                    // Remove the played apple from the player's hand
                    ArrayList<String> hand = ctx.getPlayerInfos().get(i).getHand();
                    hand.remove(chosenAppleIndex);
                    ctx.getPlayerInfos().get(i).setHand(hand);
                }
            }catch (Exception e) {
                System.out.println("Error receiving response for play: " + e.getMessage());
            }

        }
        
    }
}
