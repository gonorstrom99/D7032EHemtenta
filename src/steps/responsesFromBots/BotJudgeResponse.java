package steps.responsesFromBots;

import java.util.ArrayList;
import core.StepInterface;
import core.GameContext;
import core.PlayedCard;
import core.PlayerInfo;
import network.GameIO;

public class BotJudgeResponse implements StepInterface {
    @Override
    public void execute(GameContext ctx, GameIO io) {
        for (int i = 0; i < ctx.getAmountOfPlayers(); i++) {
            try {
                if (ctx.getPlayerInfos().get(i).isJudge()&&ctx.getPlayerInfos().get(i).getIsBot()) {
                    //always picks the first card
                    
                    PlayedCard winnerAnswer = ctx.getPlayedApples().get(0);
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
