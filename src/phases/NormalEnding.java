package phases;

import core.GameContext;
import core.phaseInterfaces.EndPhase;
import network.GameIO;
import steps.ending.normalsteps.AnnounceWinner;
public class NormalEnding implements EndPhase {
    private final AnnounceWinner announceWinner = new AnnounceWinner();
    @Override
    public void execute(GameContext ctx, GameIO io) {
        announceWinner.execute(ctx, io);
    }
}
