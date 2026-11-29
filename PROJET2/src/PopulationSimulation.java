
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
    private final TerminalVisualizer visualizer;

    public PopulationSimulation(List<Agent> population, int maxRounds, long seed, long delayMillis) {
        this.population = new ArrayList<>(population);
        this.maxRounds = maxRounds;
        this.random = new Random(seed);
        this.visualizer = new TerminalVisualizer(delayMillis);
    }



    private void shareSuccessfulObservations(
            Map<Agent, Integer> previousMemorySizes) {

        for (Agent sender : population) {

            int previousSize = previousMemorySizes.get(sender);

            List<Observation> newObservations =
                    sender.getMemory().subList(
                            previousSize,
                            sender.getMemory().size()
                    );

            for (Observation observation : newObservations) {

                if (!observation.isSuccess()) {
                    continue;
                }

                for (Agent receiver : population) {
                        receiver.addSharedMemory(observation);
                        //System.out.println(sender.getType() + " shared " + observation.getPartnerColor() + " with another agent");

                }
            }
        }
    }



    public int run() {

        initializePopulation();

        int rounds = 0;

        visualizer.display(population, rounds, new ArrayList<>());

        while (rounds < maxRounds && !hasConverged()) {
            // Remember memory sizes before this round's encounters
            Map<Agent, Integer> previousMemorySizes = new HashMap<>();

            for (Agent agent : population) {
                previousMemorySizes.put(agent, agent.getMemory().size());
            }

            // 1. Randomly shuffle the population
            Collections.shuffle(population, random);

            // 2. Pair agents and play one encounter
            List<Agent> pairedAgents = new ArrayList<>();

            List<String> encounters = new ArrayList<>();

            for (int i = 0; i + 1 < population.size(); i += 2) {

                Agent agent1 = population.get(i);
                Agent agent2 = population.get(i + 1);

                Color color1 = agent1.getColor();
                Color color2 = agent2.getColor();

                Simulation simulation = new Simulation(agent1, agent2);
                simulation.playRound();

                int reward = (color1 == color2) ? 1 : 0;

                encounters.add(
                        color1 + " vs " + color2 +
                                " -> " + (reward == 1 ? "SUCCESS (+1 each)" : "NO REWARD")
                );

                pairedAgents.add(agent1);
                pairedAgents.add(agent2);
            }

            // Share successful observations between agents of the same type
            shareSuccessfulObservations(previousMemorySizes);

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

            visualizer.display(population, rounds, encounters);
        }

        // 5. Display results
        System.out.println("---------- SIMULATION RESULTS ----------");
        System.out.println("Rounds played: " + rounds);
        System.out.println("Converged: " + hasConverged());

        if (hasConverged()) {
            System.out.println("Winning colour: " + population.getFirst().getColor());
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

        Color firstColor = population.getFirst().getColor();

        for (Agent agent : population) {
            if (agent.getColor() != firstColor) {
                return false;
            }
        }

        return true;
    }
}
