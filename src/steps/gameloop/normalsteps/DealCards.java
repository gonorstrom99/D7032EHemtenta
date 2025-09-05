package steps.gameloop.normalsteps;

import core.StepInterface;
import network.GameIO;

import java.util.ArrayList;

import core.GameContext;
import core.PlayerInfo;

public class DealCards implements StepInterface {
    @Override
    public void execute(GameContext ctx, GameIO io) {
        try {
            ArrayList<String> redApples = ctx.getRedApples();

            for (PlayerInfo player : ctx.getPlayerInfos()) {
                int cardsNeeded = 7 - player.getHand().size();

                for (int i = 0; i < cardsNeeded; i++) {
                    if (!ctx.getRedApples().isEmpty()) {
                        String card = redApples.remove(0);
                        player.addCardToHand(card);
                    } else {
                        throw new RuntimeException("Not enough cards to deal to all players in DealCards.execute()");
                    }
                }
            }

            ctx.setRedApples(redApples);
        } catch (Exception e) {
            throw new RuntimeException("Error occurred while dealing cards in DealCards.execute()", e);
        }
    }
}
