package test.java.steps.setup;

import core.GameContext;
import network.GameIO;
import steps.setup.normalsteps.ReadCardDecks;
public class TestingReadCardDecks {
    GameContext ctx = new GameContext(1, 3);
    GameIO io = new GameIO(2024);
    private final ReadCardDecks readCardDecks = new ReadCardDecks();
    public void execute() {
        readCardDecks.execute(ctx, io);
        if (ctx.getRedApples().get(5).equals("[A Can Of Worms] - Now you've opened it.")) 
        {
            System.out.println("passed");
        }else{
            System.out.println("failed");
        }
        System.out.println(ctx.getRedApples().get(5));
    }
    public static void main(String[] args) {
        new TestingReadCardDecks().execute();
    }

}
