package src;

import java.util.ArrayList;
import java.util.List;

public class Agent {

    private UpdateRule updateRule;
    private List<Observation> memory = new ArrayList<>();

    private Color color;
    private int score;

    private List<Color> sharedMemory = new ArrayList<>();
    private AgentType agentType;

    public Agent(UpdateRule updateRule, AgentType agentType) {
        this.updateRule = updateRule;
        this.agentType = agentType;
    }

    public void addObservation(Observation observation) {
        memory.add(observation);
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
        return type;
    }

    public void addScore(int score) {
        this.score += score;
    }

    public int getScore() {
        return score;
    }

    public List<Color> getSharedMemory() {
        return sharedMemory;
    }

    public void addSharedColor(Color color) {
        sharedMemory.add(color);
    }
}