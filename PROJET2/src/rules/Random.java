package src.rules;


import src.Agent;
import src.Color;
import src.RuleType;
import src.UpdateRule;


public class Random implements UpdateRule {

    private final java.util.Random random = new java.util.Random(42); // Fixing Random Seed for reproducible results

    @Override
    public RuleType getUpdateRuleType() {
        return RuleType.RANDOM;
    }

    @Override
    public Color chooseColor(Agent agent) {
        if(agent.isStubborn() && !agent.getMemory().isEmpty()) {
            return agent.getMemory().getLast().getMyColor();
        }
        int randomNum = random.nextInt(2);
        return Color.values()[randomNum];
    }
}
