package steps.ending.normalsteps;

import core.GameContext;
import core.StepInterface;
import network.GameIO;

public class AnnounceWinner implements StepInterface {    
    @Override
    public void execute(GameContext ctx, GameIO io) {
        try {
            int i = ctx.getWinner();
            System.out.println("player " + i + " has won the game with " + ctx.getWinCondition() + " cards");
            io.broadcastMessage("player " + i + " has won the game with " + ctx.getWinCondition() + " cards");
        } catch (Exception e) {
            throw new RuntimeException("Error occurred while announcing winner in AnnounceWinner.execute()", e);
        }
    }
}
