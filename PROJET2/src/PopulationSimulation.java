
package src;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class PopulationSimulation {

    private final List<Agent> population;
    private final int maxRounds;
    private final Random random;

    public PopulationSimulation(List<Agent> population, int maxRounds, long seed) {
        this.population = new ArrayList<>(population);
        this.maxRounds = maxRounds;
        this.random = new Random(seed);
    }

    private void shareMemories() {

        for (Agent receiver : population) {

            for (Agent sender : population) {

                if (receiver != sender &&
                        receiver.getType() == sender.getType()) {

                    for (Observation observation : sender.getMemory()) {
                        receiver.addSharedMemory(observation);
                    }
                }
            }
        }
    }

    public int run() {

        initializePopulation();

        int rounds = 0;

        while (rounds < maxRounds && !hasConverged()) {

            // 1. Randomly shuffle the population
            Collections.shuffle(population, random);

            // 2. Pair agents and play one encounter
            List<Agent> pairedAgents = new ArrayList<>();

            for (int i = 0; i + 1 < population.size(); i += 2) {

                Agent agent1 = population.get(i);
                Agent agent2 = population.get(i + 1);

                Simulation simulation = new Simulation(agent1, agent2);
                simulation.playRound();

                pairedAgents.add(agent1);
                pairedAgents.add(agent2);
            }

            // 3. Calculate new colours WITHOUT applying them yet
            Map<Agent, Color> nextColors = new HashMap<>();

            for (Agent agent : pairedAgents) {
                Color nextColor = agent.getUpdateRule().chooseColor(agent);
                nextColors.put(agent, nextColor);
            }

            // 4. Apply all colour changes simultaneously
            for (Map.Entry<Agent, Color> entry : nextColors.entrySet()) {
                entry.getKey().setColor(entry.getValue());
            }

            rounds++;
        }

        // 5. Display results
        System.out.println("---------- SIMULATION RESULTS ----------");
        System.out.println("Rounds played: " + rounds);
        System.out.println("Converged: " + hasConverged());

        if (hasConverged()) {
            System.out.println("Winning colour: " + population.get(0).getColor());
        }

        return rounds;
    }

    private void initializePopulation() {

        for (Agent agent : population) {
            Color initialColor = random.nextBoolean() ? Color.RED : Color.BLUE;
            agent.setColor(initialColor);
        }
    }

    private boolean hasConverged() {

        if (population.isEmpty()) {
            return false;
        }

        Color firstColor = population.get(0).getColor();

        for (Agent agent : population) {
            if (agent.getColor() != firstColor) {
                return false;
            }
        }

        return true;
    }
}
