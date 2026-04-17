import java.util.Scanner;

public class ThreatAssessor {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter the target's estimated power level (1-10000): ");
            int powerLevel = input.nextInt();
            
            // Evaluate threat level using conditional logic
            if (powerLevel >= 8000) {
                System.out.println("Threat Level: DRAGON. Multiple S-Class heroes required.");
            } else if (powerLevel >= 4000) {
                System.out.println("Threat Level: DEMON. S-Class or multiple A-Class heroes required.");
            } else if (powerLevel >= 1000) {
                System.out.println("Threat Level: TIGER. A-Class hero required.");
            } else {
                System.out.println("Threat Level: WOLF. Any hero can dispatch.");
            }
        }
    }
} 