package core.phaseInterfaces;

import core.GameContext;
import network.GameIO;

public interface EndPhase {
        void execute(GameContext ctx, GameIO io);

}
