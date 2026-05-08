import java.util.Scanner;

public class ThreatAssessor {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int powerLevel;
            do {
                System.out.print("\nEnter the target's estimated power level (1-9000), or 0 to quit: ");
                powerLevel = input.nextInt();

                if (powerLevel == 0) {
                    System.out.println("Exiting. Stay safe, hero.");
                    break;
                }

                // Evaluate threat level using conditional logic
                if(powerLevel > 9000){
                    System.out.println("\nIt's Over 9000 only Goku can save you\n");
                }else if (powerLevel == 9000) {
                    System.out.println("\nThreat Level: DRAGON. Multiple S-Class heroes required.");
                } else if(powerLevel > 9000){
                    System.out.println("It's Over 9000 only Goku can save you");
                }else if (powerLevel >= 4000) {
                    System.out.println("\nThreat Level: DEMON. S-Class or multiple A-Class heroes required.");
                } else if (powerLevel >= 1000) {
                    System.out.println("\nThreat Level: TIGER. A-Class hero required.");
                } else if (powerLevel < 1000) {
                    System.out.println("\nThreat Level: WOLF. Any hero can dispatch.");
                } else if (powerLevel < 0) {
                    System.out.println("\nHas no Threat Level");
                } else if(powerLevel > 9000){
                    System.out.println("It's Over 9000 only Goku can save you");
                }
            } while (true);
        }
    }
} 