package steps.setup.normalsteps;

import java.util.Random;

import core.GameContext;
import core.PlayerInfo;
import core.StepInterface;
import network.GameIO;

public class RandomizeJudge implements StepInterface {
    @Override
    public void execute(GameContext ctx, GameIO io) {
        try {
            Random random = new Random();
            int amountOfPlayers = ctx.getAmountOfPlayers();
            int randomIndex = random.nextInt(amountOfPlayers);
            PlayerInfo newJudge = ctx.getPlayerInfos().get(randomIndex);
            newJudge.setJudge(true);
        } catch (Exception e) {
            throw new RuntimeException("Error occurred while randomizing judge in RandomizeJudge.execute()", e);
        }
    }
}
