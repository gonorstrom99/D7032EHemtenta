package phases;

import core.GameContext;
import core.phaseInterfaces.SetupPhase;
import network.GameIO;
import steps.setup.normalsteps.*;

public class NormalSetup implements SetupPhase {
    private final SetupWinCondition setupWinCondition = new SetupWinCondition();
    private final SetupPlayers setupPlayers = new SetupPlayers();
    private final ReadCardDecks readCardDecks = new ReadCardDecks();
    private final ShuffleCards shuffleCards = new ShuffleCards();
    // private final DealCards dealCards = new DealCards();
    private final RandomizeJudge randomizeJudge = new RandomizeJudge();
    @Override
    public void execute(GameContext ctx, GameIO io) {
        System.out.println("startsetup");      // prints with newline

        setupWinCondition.execute(ctx, io); 
        ctx.getAmountOfPlayers();
        io.setupConnections(ctx.getAmountOfRealPlayers()); //sets up the connections.
        setupPlayers.execute(ctx, io);  //sets up the players.
        readCardDecks.execute(ctx, io); //reads the card decks.
        shuffleCards.execute(ctx, io); //shuffles the cards.
        // dealCards.execute(ctx, io); //deals the cards.
        randomizeJudge.execute(ctx, io);//sets a random judge.
        System.out.println("endsetup");      // prints with newline

        // gameLoop(); //put this in my implementation of game instead,
        //normalsetup -> normalgameloop -> normalending inside the implementation
    }

}
