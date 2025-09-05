package steps.setup.normalsteps;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

import core.GameContext;
import core.StepInterface;
import network.GameIO;

public class ReadCardDecks implements StepInterface {
    ArrayList<String> redApples;
    ArrayList<String> greenApples;

    @Override
    public void execute(GameContext ctx, GameIO io) {
        try {
            redApples = new ArrayList<>(
                Files.readAllLines(Paths.get("src/cards/redApples.txt"), StandardCharsets.ISO_8859_1)
            );
            greenApples = new ArrayList<>(
                Files.readAllLines(Paths.get("src/cards/greenApples.txt"), StandardCharsets.ISO_8859_1)
            );

            ctx.setRedApples(redApples);
            ctx.setGreenApples(greenApples);
        } catch (Exception e) {
            throw new RuntimeException("Error occurred while reading card decks in ReadCardDecks.execute()", e);
        }
    }
}
