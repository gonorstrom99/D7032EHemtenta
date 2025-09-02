package phases;

import core.GameContext;
import core.phaseInterfaces.LoopPhase;
import network.GameIO;
import steps.gameloop.normalsteps.*;

public class NormalGameLoop implements LoopPhase {
    private final ChooseGreenApple chooseGreenApple = new ChooseGreenApple();
    private final PlayApple playApple = new PlayApple();
    private final JudgingByJudge judgingByJudge = new JudgingByJudge();
    private final ShowAnswers showAnswers = new ShowAnswers();
    private final SwitchJudge switchJudge = new SwitchJudge();
    private final CheckWinner checkWinner = new CheckWinner();
    private final DealCards dealCards = new DealCards();
    // private final ShowAnswers showAnswers = new ShowAnswers();
    int j=0;
    @Override
    public void execute(GameContext ctx, GameIO io) {
        while (ctx.getWinner()==-1) {//while nobody has won
            dealCards.execute(ctx, io);

            chooseGreenApple.execute(ctx, io);
            playApple.execute(ctx, io);
            showAnswers.execute(ctx, io);
            judgingByJudge.execute(ctx, io);
            switchJudge.execute(ctx, io);
            checkWinner.execute(ctx, io);
            
        }
    }
}
