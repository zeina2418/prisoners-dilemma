
package src.rules;

import src.*;

public class CommunicationOnSuccess implements UpdateRule {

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

        long redCount = agent.getSharedMemory().stream()
                .filter(obs -> obs.getPartnerColor() == Color.RED)
                .count();

        long blueCount = agent.getSharedMemory().stream()
                .filter(obs -> obs.getPartnerColor() == Color.BLUE)
                .count();

        if (redCount > blueCount) {
            return Color.RED;
        } else if (blueCount > redCount) {
            return Color.BLUE;
        } else {
            return random.chooseColor(agent);
        }
    }
}
