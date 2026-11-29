package src;

public class Observation {
    private final Color myColor;
    private final Color partnerColor;
    private final int reward;
    private final boolean success;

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