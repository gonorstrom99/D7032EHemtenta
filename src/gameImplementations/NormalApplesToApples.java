package gameImplementations;
import core.GameContext;
import network.GameIO;
import phases.NormalGameLoop;
import phases.NormalSetup;
import phases.NormalEnding;
public class NormalApplesToApples {
    public static void main(String[] args) {
        final NormalSetup setup = new NormalSetup();
        final NormalGameLoop gameLoop = new NormalGameLoop();
        final NormalEnding ending = new NormalEnding();
        int port = 2024;
        int amountOfRealPlayers = Integer.parseInt(args[0]);
        int amountOfBots=0;

        if (amountOfRealPlayers<4){
            amountOfBots = 4-amountOfRealPlayers;
        }
        GameIO io = new GameIO(port);
        //int amountOfPlayers=2;
        GameContext ctx = new GameContext(amountOfRealPlayers, amountOfBots);
        
        System.out.println("starting setup");      // prints with newline
        setup.execute(ctx, io);
        System.out.println("starting gameloop");
        gameLoop.execute(ctx, io);
        System.out.println("ending");
        ending.execute(ctx, io);
    }
    
}
