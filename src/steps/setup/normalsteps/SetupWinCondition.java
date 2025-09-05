package steps.setup.normalsteps;
import core.GameContext;
import core.StepInterface;
import network.GameIO;

public class SetupWinCondition implements StepInterface {
    @Override
    public void execute(GameContext ctx, GameIO io) {
        try {
            final int amountOfPlayers = ctx.getPlayerInfos().size();
            if (amountOfPlayers <= 4) {
                ctx.setWinCondition(8);
            } else if (amountOfPlayers == 5) {
                ctx.setWinCondition(7);
            } else if (amountOfPlayers == 6) {
                ctx.setWinCondition(6);
            } else if (amountOfPlayers == 7) {
                ctx.setWinCondition(5);
            } else {
                ctx.setWinCondition(4);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error occurred while setting up win condition in SetupWinCondition.execute()", e);
        }
    }
}
