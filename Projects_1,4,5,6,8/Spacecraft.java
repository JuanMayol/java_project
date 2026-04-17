/**
 * The Spacecraft class represents a standard vessel within the fleet.
 * It serves as the base superclass for more specialized ship types.
 * * @author Juan Mayol Mercado
 * @version 1.0
 */
public class Spacecraft{
    
    // Protected variables allow subclasses to access them directly
    protected String vesselName;
    protected int hullIntegrity;

    /**
     * Constructor to initialize a new standard Spacecraft.
     * @param vesselName The designated name of the ship.
     */
    public Spacecraft(String vesselName) {
        this.vesselName = vesselName;
        this.hullIntegrity = 100; // Default health for all new ships
    }

    /**
     * Prints the current operational status of the vessel.
     */
    public void displayStatus() {
        System.out.println("Vessel: " + vesselName + " | Hull Integrity: " + hullIntegrity + "%");
    }

    /**
     * Executes the primary function of the standard spacecraft.
     */
    public void performAction() {
        System.out.println(vesselName + " is engaging standard sub-light thrusters.");
    }
} 