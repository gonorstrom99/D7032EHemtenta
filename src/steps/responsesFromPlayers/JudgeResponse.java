package steps.responsesFromPlayers;
import core.StepInterface;
import network.GameIO;
import core.GameContext;
import core.PlayedCard;
import core.PlayerInfo;
import java.util.ArrayList;

public class JudgeResponse implements StepInterface {
    @Override
    public void execute(GameContext ctx, GameIO io) {
        for (int i = 0; i < ctx.getAmountOfPlayers(); i++) {
            try {
                if (ctx.getPlayerInfos().get(i).isJudge()&&!ctx.getPlayerInfos().get(i).getIsBot()) {
                    String response = io.receiveMessageFromClient(i);
                    PlayedCard winnerAnswer = ctx.getPlayedApples().get(Integer.parseInt(response));
                    ArrayList<PlayerInfo> playerInfos = ctx.getPlayerInfos();
                    playerInfos.get(winnerAnswer.getPlayerID()).addWonGreenApple(ctx.getChosenGreenApple());
                    // showJudging(winnerAnswer.getPlayerID, winnerAnswer.getRedApple());
                    String message = "Player " + winnerAnswer.getPlayerID() + " won with the apple: " + winnerAnswer.getRedApple();
                    io.broadcastMessage(message);
                    ArrayList<PlayedCard> playedApples = ctx.getPlayedApples();
                    playedApples.clear();
                    ctx.setPlayedApples(playedApples);
                }
            } catch (Exception e) {
                System.out.println("Error receiving response: " + e.getMessage());
            }
        }
    }
}
