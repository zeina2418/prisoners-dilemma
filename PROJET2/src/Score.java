package src;

public class Score {
    void calculateScore(Player p1, Player p2) {
        if(p1.getLastColor() == p2.getLastColor()) { // If we got the same color each player gets a point
            p1.addScore(1);
            p2.addScore(1);
        }
    }

}
