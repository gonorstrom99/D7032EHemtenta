package steps.gameloop.normalsteps;

import core.StepInterface;
import java.util.ArrayList;
import java.util.Collections;

import core.GameContext;
import network.GameIO;
import core.PlayedCard;

public class ShowAnswers implements StepInterface {
    @Override
    public void execute(GameContext ctx, GameIO io) {
        try {
            ArrayList<PlayedCard> playedApples = ctx.getPlayedApples();
            Collections.shuffle(playedApples);

            StringBuilder answersMessage = new StringBuilder(
                "showAnswers " + playedApples.size() + " Submitted Answers:\n"
            );

            for (int i = 0; i < playedApples.size(); i++) {
                answersMessage
                    .append(i)
                    .append(". ")
                    .append(playedApples.get(i).getRedApple())
                    .append("\n");
            }

            io.broadcastMessage(answersMessage.toString());
        } catch (Exception e) {
            throw new RuntimeException("Error occurred while showing answers in ShowAnswers.execute()", e);
        }
    }
}
