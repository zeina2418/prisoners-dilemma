
package src;

import src.rules.*;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        if (args.length == 0) {
            printUsage();
            return;
        }

        String mode = args[0].toLowerCase();

        int populationSize = 100;
        int maxRounds = 1000;
        long seed = 42;

        UpdateRule updateRule;

        try {

            switch (mode) {

                case "majority":
                    updateRule = new MajoritySimple();
                    break;

                case "strongest":
                    updateRule = new StrongestCumulativeReward();
                    break;

                case "tmajority":
                    updateRule = new MajorityType();
                    break;

                case "communication":
                    updateRule = new CommunicationOnSuccess();
                    break;

                case "recent":
                    updateRule = new RecentMajority();
                    break;

                default:
                    printUsage();
                    return;
            }

            if (args.length > 1) {
                populationSize = Integer.parseInt(args[1]);
            }

            if (args.length > 2) {
                maxRounds = Integer.parseInt(args[2]);
            }

            if (args.length > 3) {
                seed = Long.parseLong(args[3]);
            }

            if (populationSize <= 0 || maxRounds <= 0) {
                System.out.println("Invalid parameters.");
                return;
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid numeric argument.");
            printUsage();
            return;
        }

        // Create the population
        List<Agent> population = new ArrayList<>();

        for (int i = 0; i < populationSize; i++) {

            AgentType type = (i % 2 == 0)
                    ? AgentType.TYPE_A
                    : AgentType.TYPE_B;

            population.add(new Agent(updateRule, type));
        }

        System.out.println("Starting population simulation...");
        System.out.println("Update rule: " + updateRule.getUpdateRuleType());
        System.out.println("Population size: " + populationSize);
        System.out.println("Maximum rounds: " + maxRounds);
        System.out.println("Seed: " + seed);

        // Run the simulation
        PopulationSimulation simulation = new PopulationSimulation(population, maxRounds, seed, 300);

        simulation.run();
    }

    private static void printUsage() {

        System.out.println("Usage:");
        System.out.println("  majority [populationSize] [maxRounds] [seed]");
        System.out.println("  strongest [populationSize] [maxRounds] [seed]");
    }
}
