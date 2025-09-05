package core;

import network.GameIO;

public interface StepInterface {
    void execute(GameContext ctx, GameIO io) throws Exception;
}
