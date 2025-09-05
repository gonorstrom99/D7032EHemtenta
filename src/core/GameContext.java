package core;

import java.util.ArrayList;
// import java.util.List;

// import network.GameIO;


// class PlayedApple {
//     public int playerID;
//     public String redApple;
//     public PlayedApple(int playerID, String redApple) {
//         this.playerID = playerID;
//         this.redApple = redApple;
//     }
// }



public class GameContext {
    
    private int amountOfPlayers;
    private int amountOfBots;
    private int amountOfRealPlayers;
    private ArrayList<PlayerInfo> playerInfos = new ArrayList<>();  // List of PlayerInfo objects
    private ArrayList<String> redApples;
    private ArrayList<String> greenApples;
    private String chosenGreenApple;
    private int winCondition;
    private int winner = -1;
    private String winnerCard;
    private ArrayList<PlayedCard> playedApples = new ArrayList<>();

    public GameContext(int amountOfRealPlayers, int amountOfBots) {
        this.amountOfBots=amountOfBots;
        this.amountOfRealPlayers=amountOfRealPlayers;
        this.amountOfPlayers=amountOfRealPlayers+amountOfBots;
    }
    public int getAmountOfRealPlayers() {
        return amountOfRealPlayers;
    }
    
    public int getAmountOfBots() {
        return amountOfBots;
    }
    public int getAmountOfPlayers() {
        return amountOfPlayers;
    }
    public int getWinCondition() {
    return winCondition;
    }

    public void setWinCondition(int winCondition) {
        this.winCondition = winCondition;
    }

    public ArrayList<PlayerInfo> getPlayerInfos() {
    return playerInfos;
    }

    public void setPlayerInfos(ArrayList<PlayerInfo> playerInfos) {
        this.playerInfos = playerInfos;
    }

    public void addPlayerInfo(int playerId, boolean judge) {
        this.playerInfos.add(new PlayerInfo(playerId, judge,false));
    }

    public void addBotPlayerInfo(int playerId, boolean judge) {
        this.playerInfos.add(new PlayerInfo(playerId, judge,true));
    }

    public ArrayList<String> getRedApples() {
        return redApples;
    }

    public void setRedApples(ArrayList<String> redApples) {
        this.redApples = redApples;
    }

    public ArrayList<String> getGreenApples() {
        return greenApples;
    }

    public void setGreenApples(ArrayList<String> greenApples) {
        this.greenApples = greenApples;
    }

    public int getWinner() {
        return winner;
    }

    public void setWinner(int winner) {
        this.winner = winner;
    }

    public ArrayList<PlayedCard> getPlayedApples() {
        return playedApples;
    }

    public void setPlayedApples(ArrayList<PlayedCard> playedApples) {
        this.playedApples = playedApples;
    }

    public void clearPlayedApples() {
        playedApples.clear();
    }

    public String getChosenGreenApple() {
    return chosenGreenApple;
    }

    public void setChosenGreenApple(String chosenGreenApple) {
        this.chosenGreenApple = chosenGreenApple;
    }
    public void setWinnerCard(String winnerCard) {
        this.winnerCard = winnerCard;
    }
    public String getWinnerCard() {
        return winnerCard;
    }

}

// class PlayerInfo {
//    private int playerId;
//    ArrayList<String> hand;
//    private ArrayList<String> wonGreenApples = new ArrayList();
//    private boolean judge = false;

//    public PlayerInfo(int var1, boolean var2) {
//       this.playerId = var1;
//       this.judge = var2;
//       this.hand = new ArrayList();
//    }
// }
