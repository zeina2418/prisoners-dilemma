package src;

public class Simulation {

    private final Agent agent1;
    private final Agent agent2;

    public Simulation(Agent agent1, Agent agent2) {
        this.agent1 = agent1;
        this.agent2 = agent2;
    }



    public void playRound() {

        // Save the colours BEFORE any changes
        Color color1 = agent1.getColor();
        Color color2 = agent2.getColor();

        // Calculate rewards
        int reward1 = (color1 == color2) ? 1 : 0;
        int reward2 = (color1 == color2) ? 1 : 0;

        // Update scores
        agent1.addScore(reward1);
        agent2.addScore(reward2);

        // Update memories
        agent1.addObservation(new Observation(color1, color2));
        agent2.addObservation(new Observation(color2, color1));
    }

}