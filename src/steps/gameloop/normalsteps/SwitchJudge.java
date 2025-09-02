package steps.gameloop.normalsteps;

import core.GameContext;
import core.StepInterface;
import network.GameIO;


public class SwitchJudge implements StepInterface {
    @Override
    public void execute(GameContext ctx, GameIO io) {
        int currentJudgeIndex = -1;
        for (int i = 0; i < ctx.getAmountOfPlayers(); i++) {
            if (ctx.getPlayerInfos().get(i).isJudge()) {
                currentJudgeIndex = i;
                ctx.getPlayerInfos().get(i).setJudge(false);
                break;
            }
        }
        int nextJudgeIndex = (currentJudgeIndex + 1) % ctx.getAmountOfPlayers();
        ctx.getPlayerInfos().get(nextJudgeIndex).setJudge(true);
        System.out.println("Player " + ctx.getPlayerInfos().get(nextJudgeIndex).getPlayerId() + " is now the judge.");
    }
    
}
