public class LaunchSequence {
    public static void main(String[] args) {
        System.out.println("Initiating pre-launch sequence...");
        
        // Using a while loop for system checks
        int systemsChecked = 0;
        while (systemsChecked < 3) {
            System.out.println("System " + (systemsChecked + 1) + " is GO.");
            systemsChecked++;
        }
        
        System.out.println("\nBeginning final countdown:");
        
        // Using a for loop for the countdown
        for (int i = 10; i > 0; i--) {
            System.out.println("T-minus " + i + " seconds...");
            
            // Nested conditional inside the loop
            if (i == 3) {
                System.out.println("Main engine ignition...");
            }
        }
        
        System.out.println("LIFTOFF!");
    }
}  