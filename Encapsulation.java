/*
 * ============================================================
 * 14. ENCAPSULATION
 * ============================================================
 * - Wrapping data (fields) and the code that works on it
 *   (methods) together inside a single class, while hiding
 *   internal data from direct outside access ("data hiding").
 *
 * Why it matters:
 *   1. Safety      : stops outside code from setting invalid values.
 *   2. Control     : lets you make fields read-only or write-only.
 *   3. Flexibility : you can change internal logic later without
 *                    breaking code that uses the class.
 *
 * Basic recipe in Java:
 *   - Mark fields as private.
 *   - Provide public getter and/or setter methods as needed.
 */

class Car {

    // --------------------------------------------------------
    // 1. PRIVATE FIELDS
    // --------------------------------------------------------
    // - Declared using the "private" access modifier.
    // - Accessible ONLY inside this same class (Car).
    // - Outside classes — including Main and subclasses — get
    //   a compile error if they try to read or change them directly.
    // - Prevents accidental corruption (like speed = -50).
    private String brand;
    private int speed;
    private boolean engineOn;

    // Read-only field: private + final + getter only (no setter)
    private final String chassisNumber;

    // Write-only field: private + setter only (no getter)
    private String securityPin;

    // Constructor reuses setters so creation follows the same rules
    Car(String brand, String chassisNumber, int speed) {
        this.chassisNumber = chassisNumber;
        this.engineOn = false;
        setBrand(brand);
        setSpeed(speed);
    }

    // --------------------------------------------------------
    // 2. GETTERS (Accessor Methods)
    // --------------------------------------------------------
    // - Public methods used to READ private field values safely.
    // - Naming convention:
    //     * Normal types : getFieldName()  (e.g., getSpeed())
    //     * boolean type : isFieldName()   (e.g., isEngineOn())
    // - Take no parameters and return the field's data type.
    // - Getter with NO setter = read-only field.

    public String getBrand() {
        return brand;
    }

    public int getSpeed() {
        return speed;
    }

    // boolean getter starts with "is" instead of "get"
    public boolean isEngineOn() {
        return engineOn;
    }

    // Read-only access (no setChassisNumber method provided)
    public String getChassisNumber() {
        return chassisNumber;
    }

    // --------------------------------------------------------
    // 3. SETTERS (Mutator Methods)
    // --------------------------------------------------------
    // - Public methods used to UPDATE private field values safely.
    // - Naming convention: setFieldName(newValue).
    // - Usually void and take one parameter matching the field type.
    // - Let you validate inputs and enforce related rules before
    //   updating the field.
    // - Setter with NO getter = write-only field.

    public void setBrand(String brand) {
        if (brand == null || brand.trim().isEmpty()) {
            System.out.println("Invalid brand: cannot be empty.");
            if (this.brand == null) {
                this.brand = "Unknown"; // Fallback if invalid at creation
            }
            return;
        }
        this.brand = brand;
    }

    public void setSpeed(int speed) {
        // Validation rule: reject impossible speed values
        if (speed < 0 || speed > 180) {
            System.out.println("Invalid speed (" + speed + "): must be between 0 and 180 km/h.");
            return;
        }
        this.speed = speed;
    }

    public void setEngineOn(boolean engineOn) {
        this.engineOn = engineOn;
        // Related rule: turning the engine off stops the car
        if (!engineOn) {
            this.speed = 0;
        }
    }

    // Write-only field: can be updated and checked, never directly read
    public void setSecurityPin(String securityPin) {
        if (securityPin == null || securityPin.length() != 4) {
            System.out.println("Invalid PIN: must be 4 characters.");
            return;
        }
        this.securityPin = securityPin;
        System.out.println("Security PIN updated.");
    }

    // Controlled check without exposing the actual PIN
    public boolean verifyPin(String attempt) {
        return securityPin != null && securityPin.equals(attempt);
    }

    public void showDetails() {
        System.out.println(brand + " (" + chassisNumber + ") | Engine ON: " + engineOn + " | Speed: " + speed + " km/h");
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        Car car1 = new Car("Tata Nexon", "CH-101", 0);
        car1.showDetails();

        // Direct access fails because the fields are private:
        // car1.speed = -50;               // COMPILE ERROR
        // System.out.println(car1.brand); // COMPILE ERROR

        System.out.println("\n--- Using getters ---");
        System.out.println("Brand   : " + car1.getBrand());
        System.out.println("Chassis : " + car1.getChassisNumber());
        System.out.println("Speed   : " + car1.getSpeed() + " km/h");
        System.out.println("Engine  : " + car1.isEngineOn());

        System.out.println("\n--- Using setters (valid & invalid) ---");
        car1.setEngineOn(true);
        car1.setSpeed(80);     // Accepted
        car1.setSpeed(-50);    // Rejected by validation
        car1.setSpeed(250);    // Rejected by validation
        car1.setBrand("   ");  // Rejected by validation
        car1.showDetails();

        System.out.println("\n--- Related rule inside setter ---");
        car1.setEngineOn(false); // Also resets speed to 0
        car1.showDetails();

        System.out.println("\n--- Write-only field (setter, no getter) ---");
        car1.setSecurityPin("123");  // Rejected
        car1.setSecurityPin("4829"); // Accepted
        // car1.getSecurityPin();    // COMPILE ERROR: no getter exists
        System.out.println("PIN 4829 matches? " + car1.verifyPin("4829"));
        System.out.println("PIN 0000 matches? " + car1.verifyPin("0000"));
    }
}

/*
 * ============================================================
 * EXPECTED OUTPUT
 * ============================================================
 * Tata Nexon (CH-101) | Engine ON: false | Speed: 0 km/h
 *
 * --- Using getters ---
 * Brand   : Tata Nexon
 * Chassis : CH-101
 * Speed   : 0 km/h
 * Engine  : false
 *
 * --- Using setters (valid & invalid) ---
 * Invalid speed (-50): must be between 0 and 180 km/h.
 * Invalid speed (250): must be between 0 and 180 km/h.
 * Invalid brand: cannot be empty.
 * Tata Nexon (CH-101) | Engine ON: true | Speed: 80 km/h
 *
 * --- Related rule inside setter ---
 * Tata Nexon (CH-101) | Engine ON: false | Speed: 0 km/h
 *
 * --- Write-only field (setter, no getter) ---
 * Invalid PIN: must be 4 characters.
 * Security PIN updated.
 * PIN 4829 matches? true
 * PIN 0000 matches? false
 */