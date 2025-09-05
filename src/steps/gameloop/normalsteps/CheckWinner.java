package steps.gameloop.normalsteps;

import core.GameContext;
import core.StepInterface;
import network.GameIO;

public class CheckWinner implements StepInterface {
    @Override
    public void execute(GameContext ctx, GameIO io) {
        try {
            for (int i = 0; i < ctx.getAmountOfPlayers(); i++) {
                if (ctx.getPlayerInfos().get(i).getWonGreenApples().size() >= ctx.getWinCondition()) {
                    ctx.setWinner(i);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Error occurred while checking winner in CheckWinner.execute()", e);
        }
    }
}
