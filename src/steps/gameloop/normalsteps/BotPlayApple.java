package steps.gameloop.normalsteps;

import java.util.ArrayList;

import core.GameContext;
import core.PlayedCard;
import core.StepInterface;  
import network.GameIO;

public class BotPlayApple implements StepInterface {
    @Override
    public void execute(GameContext ctx, GameIO io) {
        try {
            for (int i = 0; i < ctx.getAmountOfPlayers(); i++) {
                if (!ctx.getPlayerInfos().get(i).isJudge() && ctx.getPlayerInfos().get(i).getIsBot()) {
                    String chosenApple = ctx.getPlayerInfos().get(i).getHand().get(0);

                    // Create a PlayedCard instance with the chosen apple
                    PlayedCard playedApple = new PlayedCard(i, chosenApple);
                    ArrayList<PlayedCard> playedApples = ctx.getPlayedApples();
                    playedApples.add(playedApple);

                    // Remove the played apple from the player's hand
                    ArrayList<String> hand = ctx.getPlayerInfos().get(i).getHand();
                    hand.remove(0);
                    ctx.getPlayerInfos().get(i).setHand(hand);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Error occurred while bot playing apple in BotPlayApple.execute()", e);
        }
    }
}
