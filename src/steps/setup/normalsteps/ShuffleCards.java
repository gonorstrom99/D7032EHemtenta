package steps.setup.normalsteps;
import java.util.ArrayList;
import java.util.Collections;

import core.GameContext;
import core.StepInterface;
import network.GameIO;

public class ShuffleCards implements StepInterface {
    ArrayList<String> redApples;
    ArrayList<String> greenApples;
    @Override
    public void execute(GameContext ctx, GameIO io) {
        try {
            // Shuffles the cards.
            redApples = ctx.getRedApples();
            greenApples = ctx.getGreenApples();
            Collections.shuffle(redApples);
            Collections.shuffle(greenApples);
            ctx.setRedApples(redApples);
            ctx.setGreenApples(greenApples);
        } catch (Exception e) {
            throw new RuntimeException("Error occurred while shuffling cards in ShuffleCards.execute()", e);
        }
    }
}
