package steps.gameloop.normalsteps;

import java.util.List;

import core.GameContext;
import core.StepInterface;
import network.GameIO;
import steps.responsesFromPlayers.PlayResponse;
import steps.responsesFromBots.BotPlayResponse;

public class PlayApple implements StepInterface {

    private PlayResponse playResponse = new PlayResponse();
    private BotPlayResponse botPlayResponse = new BotPlayResponse();

    @Override
    public void execute(GameContext ctx, GameIO io) {
        try {
            ctx.clearPlayedApples();
            System.out.println("playApple");
            System.out.println("Sending: play");

            for (int i = 0; i < ctx.getAmountOfRealPlayers(); i++) {
                if (!ctx.getPlayerInfos().get(i).isJudge()) {
                    List<String> hand = ctx.getPlayerInfos().get(i).getHand();
                    String handMessage = String.join("#", hand);
                    io.sendMessageToClient(i, "play " + handMessage);
                }
            }

            playResponse.execute(ctx, io);
            botPlayResponse.execute(ctx, io);
        } catch (Exception e) {
            throw new RuntimeException("Error occurred while executing PlayApple in PlayApple.execute()", e);
        }
    }
}
