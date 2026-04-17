import java.util.ArrayList;

/**
 * The FleetManager class is the main entry point of the program.
 * It demonstrates object instantiation, inheritance polymorphism, and clean code practices.
 */
public class FleetManager {

    public static void main(String[] args) {
        
        // BEST PRACTICE: Descriptive list name, clear typing.
        ArrayList<Spacecraft> activeFleetList = new ArrayList<>();

        // Instantiate the base object
        Spacecraft cargoShip = new Spacecraft("CX-5 Cargo Cruiser");
        
        // Instantiate the specialized subclass object
        FighterShip interceptor = new FighterShip("TILT-Interceptor", 8500);

        // Add objects to the tracking list
        activeFleetList.add(cargoShip);
        activeFleetList.add(interceptor);

        System.out.println("--- Fleet Initialization Sequence ---");

        // BEST PRACTICE: Utilizing an enhanced for-loop with a highly readable iterator variable.
        for (Spacecraft currentVessel : activeFleetList) {
            
            currentVessel.displayStatus();
            
            // This demonstrates polymorphism: 
            // Java knows to call the standard action for the Spacecraft, 
            // but the overridden combat action for the FighterShip.
            currentVessel.performAction(); 
            
            System.out.println("-----------------------------------");
        }
    }
} 