package src;

public class Observation {
    private Color myColor;
    private Color partnerColor;
    private int reward;
    private boolean success;

    public Observation(Color myColor, Color partnerColor) {
        this.myColor = myColor;
        this.partnerColor = partnerColor;
        this.reward = myColor == partnerColor ? 1 : 0;
        this.success = reward > 0;
    }

    public Color getMyColor() {
        return myColor;
    }

    public Color getPartnerColor() {
        return partnerColor;
    }

    public int getReward() {
        return reward;
    }

    public boolean isSuccess() {
        return success;
    }
}