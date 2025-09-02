package core.phaseInterfaces;

import core.GameContext;
import network.GameIO;

public interface LoopPhase {
    void execute(GameContext ctx, GameIO io);

}
