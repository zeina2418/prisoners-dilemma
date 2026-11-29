
package src.rules;

import src.*;
import java.util.List;

public class RecentMajority implements UpdateRule {

    private final UpdateRule random = new Random();

    @Override
    public RuleType getUpdateRuleType() {
        return RuleType.RECENT_MAJORITY;
    }

    @Override
    public Color chooseColor(Agent agent) {

        if(agent.isStubborn() && !agent.getMemory().isEmpty()) {
            return agent.getMemory().getLast().getMyColor();
        }
        List<Observation> memory = agent.getMemory();

        if (memory.size() < 3) {
            return random.chooseColor(agent);
        }

        int start = Math.max(0, memory.size() - 3);

        long redCount = memory.subList(start, memory.size()).stream()
                .filter(obs -> obs.getPartnerColor() == Color.RED)
                .count();

        long blueCount = memory.subList(start, memory.size()).stream()
                .filter(obs -> obs.getPartnerColor() == Color.BLUE)
                .count();

        if (redCount > blueCount) return Color.RED;
        else if (blueCount > redCount) return Color.BLUE;
        else return random.chooseColor(agent);
    }
}
