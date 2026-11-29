package src;

public enum RuleType {
    MAJORITY_S, // Majority Simple
    MAJORITY_T, // Majority By Type
    COM_SUCCESS, // Communication On Success
    STRONGEST_CUMULATIVE_REWARD,   // Strongest Cumulative Reward
    RANDOM, // Random choice with fixed seed
    RECENT_MAJORITY // The majority color during only the last three encounters
}
