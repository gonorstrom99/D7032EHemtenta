package steps.gameloop.normalsteps;

import core.GameContext;
import core.StepInterface;
import network.GameIO;

public class ChooseGreenApple implements StepInterface {
    @Override
    public void execute(GameContext ctx, GameIO io) {
        try {
            if (ctx.getGreenApples().isEmpty()) {
                throw new RuntimeException("No more green apples left in ChooseGreenApple.execute()");
            }

            String chosenGreenApple = ctx.getGreenApples().remove(0);
            ctx.setChosenGreenApple(chosenGreenApple);

            System.out.println("Sending: greenApple " + chosenGreenApple);
            io.broadcastMessage("The green apple is: " + chosenGreenApple);
        } catch (Exception e) {
            throw new RuntimeException("Error occurred while choosing green apple in ChooseGreenApple.execute()", e);
        }
    }
}
