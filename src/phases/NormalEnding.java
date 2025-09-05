package phases;

import core.GameContext;
import core.StepInterface;
import network.GameIO;
import steps.ending.normalsteps.AnnounceWinner;
public class NormalEnding implements StepInterface {
    private final AnnounceWinner announceWinner = new AnnounceWinner();
    @Override
    public void execute(GameContext ctx, GameIO io) {
        announceWinner.execute(ctx, io);
    }
}
