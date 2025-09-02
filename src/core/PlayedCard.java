package core;

public class PlayedCard {
    private int playerID;
    private String redApple;
    public PlayedCard(int playerID, String redApple) {
        this.playerID = playerID;
        this.redApple = redApple;
    }
    public int getPlayerID() {
    return playerID;
    }

    public void setPlayerID(int playerID) {
        this.playerID = playerID;
    }

    public String getRedApple() {
        return redApple;
    }

    public void setRedApple(String redApple) {
        this.redApple = redApple;
    }
}