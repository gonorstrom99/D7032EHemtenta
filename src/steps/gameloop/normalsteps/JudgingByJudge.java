package steps.gameloop.normalsteps;

import core.GameContext;
import core.StepInterface;
import network.GameIO;
import steps.responsesFromBots.BotJudgeResponse;
import steps.responsesFromPlayers.JudgeResponse;

public class JudgingByJudge implements StepInterface { 
    private final JudgeResponse judgeResponse = new JudgeResponse();
    private final BotJudgeResponse botJudgeResponse = new BotJudgeResponse();

    @Override
    public void execute(GameContext ctx, GameIO io) {
        try {
            System.out.println("Sending: judge");

            for (int i = 0; i < ctx.getAmountOfRealPlayers(); i++) {
                if (ctx.getPlayerInfos().get(i).isJudge()) {
                    io.sendMessageToClient(i, "judge");
                }
            }

            judgeResponse.execute(ctx, io);
            botJudgeResponse.execute(ctx, io);
        } catch (Exception e) {
            throw new RuntimeException("Error occurred while judging in JudgingByJudge.execute()", e);
        }
    }
}
