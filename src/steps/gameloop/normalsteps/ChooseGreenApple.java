package steps.gameloop.normalsteps;

import core.GameContext;
import core.StepInterface;
import network.GameIO;


public class ChooseGreenApple implements StepInterface {
    @Override
    public void execute(GameContext ctx, GameIO io) {
        if (ctx.getGreenApples().isEmpty()) {
            System.out.println("No more green apples left.");
            return;
        }

        String chosenGreenApple = ctx.getGreenApples().remove(0);
        ctx.setChosenGreenApple(chosenGreenApple);
        System.out.println("Sending: greenApple " + chosenGreenApple);
        io.broadcastMessage("The green apple is: " + chosenGreenApple);
        
        
    }
    
}
