package steps.setup.normalsteps;

import core.GameContext;
import core.StepInterface;
import network.GameIO;

public class SetupPlayers implements StepInterface {
    @Override
    public void execute(GameContext ctx, GameIO io) {
            int playerId = 1;  // Start player IDs from 1
            System.out.println("beforeloop");      // prints with newline

            while (playerId <= ctx.getAmountOfRealPlayers()) {
                
                ctx.addPlayerInfo(playerId, false);
                playerId++;
            }
            while (playerId <= ctx.getAmountOfPlayers()) {
                
                ctx.addBotPlayerInfo(playerId, false);
                playerId++;
            }
    }
}
    

