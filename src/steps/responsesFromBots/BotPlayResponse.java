package steps.responsesFromBots;

import java.util.ArrayList;
import core.StepInterface;

import core.GameContext;
import core.PlayedCard;
import network.GameIO;

public class BotPlayResponse implements StepInterface{
    @Override
    public void execute(GameContext ctx, GameIO io) {
        for (int i = 0; i < ctx.getAmountOfPlayers(); i++) {
            try {
                if (!ctx.getPlayerInfos().get(i).isJudge()&&ctx.getPlayerInfos().get(i).getIsBot()) {
                    
                    String chosenApple = ctx.getPlayerInfos().get(i).getHand().get(0);

                    // Create a PlayedApple instance with the chosen apple
                    PlayedCard playedApple = new PlayedCard(i, chosenApple);
                    ArrayList<PlayedCard> playedApples = ctx.getPlayedApples();
                    playedApples.add(playedApple);

                    // Remove the played apple from the player's hand
                    ArrayList<String> hand = ctx.getPlayerInfos().get(i).getHand();
                    hand.remove(0);
                    ctx.getPlayerInfos().get(i).setHand(hand);
                }
            }catch (Exception e) {
                System.out.println("Error receiving response for play: " + e.getMessage());
            }

        }
        
    }
}
