/**
 * The FighterShip class is a specialized object that inherits from Spacecraft.
 * It introduces combat-specific attributes and behaviors.
 */
public class FighterShip extends Spacecraft {
    
    private final int weaponPowerLevel;

    /**
     * Constructor to initialize a specialized FighterShip.
     * @param vesselName The designated name of the ship.
     * @param weaponPowerLevel The offensive capability rating of the ship.
     */
    public FighterShip(String vesselName, int weaponPowerLevel) {
        // The 'super' keyword calls the constructor of the parent class (Spacecraft)
        super(vesselName); 
        this.weaponPowerLevel = weaponPowerLevel;
    }

    /**
     * Overrides the parent method to provide a specialized combat action.
     */
    @Override
    public void performAction() {
        System.out.println(vesselName + " locks onto target! Firing lasers at power level " + weaponPowerLevel + ".");
    }
} 