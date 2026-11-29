package src;

import java.util.ArrayList;
import java.util.List;

public class Agent {

    private final UpdateRule updateRule;
    private final List<Observation> memory = new ArrayList<>();

    private Color color;
    private int score;

    private final List<Observation> sharedMemory = new ArrayList<>();
    private final AgentType agentType;

    private final boolean stubborn;
    private final int memoryLimit;


    public Agent(UpdateRule updateRule, AgentType agentType, boolean stubborn, int memoryLimit) {
        this.updateRule = updateRule;
        this.agentType = agentType;
        this.stubborn = stubborn;
        this.memoryLimit = memoryLimit;
    }

    public void addObservation(Observation observation) {
        memory.add(observation);

        if (memoryLimit != -1 && memory.size() > memoryLimit) {
            memory.removeFirst();
        }
    }

    public List<Observation> getMemory() {
        return memory;
    }

    public UpdateRule getUpdateRule() {
        return updateRule;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public AgentType getType() {
        return agentType;
    }

    public void addScore(int score) {
        this.score += score;
    }

    public boolean isStubborn() {
        return stubborn;
    }

    public List<Observation> getSharedMemory() {
        return sharedMemory;
    }

    public void addSharedMemory(Observation observation) {
        sharedMemory.add(observation);
    }
}