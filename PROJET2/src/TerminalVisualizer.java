
package src;

import java.util.List;

public class TerminalVisualizer {

    private final long delayMillis;

    private static final String RED = "\u001B[41m  \u001B[0m";
    private static final String BLUE = "\u001B[44m  \u001B[0m";
    private static final String RESET = "\u001B[0m";

    public TerminalVisualizer(long delayMillis) {
        this.delayMillis = delayMillis;
    }

    public void display(List<Agent> population, int round,
                        List<String> encounters) {

        // Clear terminal
        System.out.print("\u001B[H\u001B[2J");
        System.out.flush();

        int redCount = 0;
        int blueCount = 0;

        for (Agent agent : population) {
            if (agent.getColor() == Color.RED) {
                redCount++;
            } else if (agent.getColor() == Color.BLUE) {
                blueCount++;
            }
        }

        System.out.println("========== T-SHIRT SIMULATION ==========");
        System.out.println("ROUND: " + round);
        System.out.println();

        // Display individual agents
        for (int i = 0; i < population.size(); i++) {

            Color color = population.get(i).getColor();

            System.out.print(
                    color == Color.RED ? RED : BLUE
            );

            if ((i + 1) % 20 == 0) {
                System.out.println();
            }
        }

        System.out.println("\n");
        System.out.println("RED  : " + redCount +
                " (" + percentage(redCount, population.size()) + "%)");

        System.out.println("BLUE : " + blueCount +
                " (" + percentage(blueCount, population.size()) + "%)");

        System.out.println("\n---------- RECENT ENCOUNTERS ----------");

        for (String encounter : encounters) {
            System.out.println(encounter);
        }

        try {
            Thread.sleep(delayMillis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private double percentage(int count, int total) {
        if (total == 0) return 0;
        return Math.round((count * 10000.0) / total) / 100.0;
    }
}
