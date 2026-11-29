package src;

import java.util.List;

public interface UpdateRule {
    RuleType getUpdateRuleType();
    Color chooseColor(
            Agent agent
    );
}
