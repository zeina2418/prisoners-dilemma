package src.rules;

import src.Agent;
import src.Color;
import src.RuleType;
import src.UpdateRule;

public class MajoritySimple implements UpdateRule {
    private final UpdateRule random = new Random();  // when we have equal amounts of Red and Blue
    @Override
    public RuleType getUpdateRuleType() {
        return RuleType.MAJORITY_S;
    }
    @Override
    public Color chooseColor(Agent agent) {
        if(agent.isStubborn() && !agent.getMemory().isEmpty()) {
            return agent.getMemory().getLast().getMyColor();
        }
        long redCount = agent.getMemory().stream().filter(obs -> obs.getPartnerColor() == Color.RED).count();
        long blueCount = agent.getMemory().stream().filter(obs -> obs.getPartnerColor() == Color.BLUE).count();

        if (redCount > blueCount) {
            return Color.RED;
        } else if (blueCount > redCount) {
            return Color.BLUE;
        } else {
            return random.chooseColor(agent); // this also works during the first moves since the first move is random
        }
    }
}
