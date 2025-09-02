package core.phaseInterfaces;

import core.GameContext;
import network.GameIO;

public interface SetupPhase {
    void execute(GameContext ctx, GameIO io);

}
