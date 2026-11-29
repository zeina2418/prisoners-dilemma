package src.rules;

import src.*;

public class StrongestCumulativeReward implements UpdateRule {

    private final UpdateRule random = new Random();
    @Override
    public RuleType getUpdateRuleType() {
        return RuleType.COM_SUCCESS;
    }

    @Override
    public Color chooseColor(Agent agent) {

        if(agent.isStubborn() && !agent.getMemory().isEmpty()) {
            return agent.getMemory().getLast().getMyColor();
        }
        long redReward = agent.getMemory().stream()
                .filter(obs -> obs.getMyColor() == Color.RED)
                .mapToInt(Observation::getReward)
                .sum();

        long blueReward = agent.getMemory().stream()
                .filter(obs -> obs.getMyColor() == Color.BLUE)
                .mapToInt(Observation::getReward)
                .sum();

        if (redReward > blueReward) {
            return Color.RED;
        } else if (blueReward > redReward) {
            return Color.BLUE;
        } else {
            return random.chooseColor(agent);
        }
    }


}
