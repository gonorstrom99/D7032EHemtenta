package core;

import java.util.ArrayList;


public class PlayerInfo {
    private int playerId;
    ArrayList<String> hand;
    private ArrayList<String> wonGreenApples = new ArrayList<String>();
    private boolean judge = false;
    private boolean isBot;

    public PlayerInfo(int var1, boolean var2, boolean isBot) {
      this.playerId = var1;
      this.judge = var2;
      this.hand = new ArrayList<String>();
      this.isBot = isBot;
   } 
   public boolean getIsBot() {
       return isBot;
   }
    public int getPlayerId() {
        return playerId;
    }

    public boolean isJudge() {
        return judge;
    }

    public void setJudge(boolean judge) {
        this.judge = judge;
    }

    public ArrayList<String> getHand() {
        return hand;
    }
    public void setHand(ArrayList<String> hand) {
        this.hand = hand;
    }

    public void addCardToHand(String card) {
        hand.add(card);
    }
    public void addWonGreenApple(String card){
        this.wonGreenApples.add(card);
    }
    public ArrayList<String> getWonGreenApples(){
        return wonGreenApples;
    }
    // public int WonGreenAppleSize(){
    //     return wonGreenApples.size();
    // }
}
