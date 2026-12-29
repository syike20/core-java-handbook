/*
 * ============================================================
 * 12. STATIC & FINAL
 * ============================================================
 * - static : makes a member belong to the CLASS, not to objects.
 *            (One shared copy in memory across all objects.)
 * - final  : locks a variable, method, or class so it cannot
 *            be reassigned, overridden, or inherited.
 */

class Car {
    String brand; // Instance variable: separate copy per object

    // --------------------------------------------------------
    // 1. STATIC VARIABLES (Class Variables)
    // --------------------------------------------------------
    // - ONE shared copy exists for the entire class.
    // - Created once when the class loads (no object needed).
    // - Updating it affects every object of the class.
    // - Best practice: access via ClassName.variableName.
    static int totalCars;
    static String showroomCity;

    // --------------------------------------------------------
    // 4. FINAL VARIABLES (Constants)
    // --------------------------------------------------------
    // - Can be assigned ONLY ONCE; cannot be changed afterwards.
    // - Naming convention for constants: UPPER_SNAKE_CASE.
    // - static final : one shared constant for the whole class.
    // - Blank final  : declared without a value; must be set once
    //                  in the constructor (or static block if static).
    static final int MAX_HIGHWAY_SPEED = 120;
    final String chassisNumber; // Blank final (set once per object)

    // --------------------------------------------------------
    // 3. STATIC BLOCK
    // --------------------------------------------------------
    // - Runs automatically ONCE when the class is first loaded,
    //   before any constructor or static method runs.
    // - Used for one-time setup of static variables.
    // - Multiple static blocks run strictly top to bottom.
    static {
        showroomCity = "Pune";
        totalCars = 0;
        System.out.println("[Static block 1] Class loaded. Showroom set to " + showroomCity);
    }

    static {
        System.out.println("[Static block 2] Highway limit: " + MAX_HIGHWAY_SPEED + " km/h");
    }

    Car(String brand, String chassisNumber) {
        this.brand = brand;
        this.chassisNumber = chassisNumber; // Assigned once here
        totalCars++;                        // Updates shared count
    }

    // --------------------------------------------------------
    // 2. STATIC METHODS (Class Methods)
    // --------------------------------------------------------
    // - Called using ClassName.methodName() without an object
    //   (this is why main() is static so the JVM can start it).
    // - Can directly access ONLY static variables & static methods.
    // - Cannot use "this" or "super" (no current object exists).
    // - Cannot be overridden in subclasses (only hidden).
    static void showShowroomStats() {
        System.out.println("Showroom: " + showroomCity + " | Total cars created: " + totalCars);
        // System.out.println(brand); // COMPILE ERROR: non-static field
    }

    // --------------------------------------------------------
    // 5. FINAL METHODS
    // --------------------------------------------------------
    // - Cannot be overridden by subclasses (locks behaviour).
    // - Can still be inherited and called by subclasses.
    // - Can still be overloaded with different parameters.
    final void startSafetyCheck() {
        System.out.println(brand + " (" + chassisNumber + "): Brakes & airbags OK.");
    }

    // Overloading a final method IS allowed
    final void startSafetyCheck(boolean includeTyres) {
        startSafetyCheck();
        if (includeTyres) {
            System.out.println(brand + ": Tyre pressure OK.");
        }
    }
}

// Subclass demonstrating the final method rule
class ElectricCar extends Car {
    ElectricCar(String brand, String chassisNumber) {
        super(brand, chassisNumber);
    }

    // COMPILE ERROR if uncommented: cannot override final method
    // void startSafetyCheck() {
    //     System.out.println("Custom check");
    // }
}

// ------------------------------------------------------------
// 6. FINAL CLASSES
// ------------------------------------------------------------
// - Cannot be extended (inherited) by any other class.
// - Prevents unwanted modification or subclassing.
// - Built-in examples: String, Math, Integer.
// - All methods inside are effectively un-overridable since
//   no child class can exist.
final class EngineCode {
    final String code;

    EngineCode(String code) {
        this.code = code;
    }

    void printCode() {
        System.out.println("Locked Engine Code: " + code);
    }
}

// COMPILE ERROR if uncommented: cannot inherit from final class
// class CustomEngineCode extends EngineCode { }

public class StaticAndFinal {
    // Runs even before main() starts
    static {
        System.out.println("[Main static block] Runs before main()");
    }

    public static void main(String[] args) {
        System.out.println("--- Program starts ---");

        // Accessing a static method before creating any Car object
        // (Loads Car and triggers Car's static blocks ONCE)
        Car.showShowroomStats();

        Car c1 = new Car("Tata Nexon", "CH-101");
        Car c2 = new Car("Maruti Swift", "CH-102");
        ElectricCar e1 = new ElectricCar("MG ZS EV", "CH-103");

        // Static variable tracks count across ALL objects
        Car.showShowroomStats();

        // Updating static variable changes it for the entire class
        Car.showroomCity = "Mumbai";
        Car.showShowroomStats();

        // Calling final method (direct + overloaded via subclass)
        c1.startSafetyCheck();
        e1.startSafetyCheck(true);

        // Final local variable
        final int warrantyYears = 3;
        // warrantyYears = 5; // COMPILE ERROR: cannot reassign

        // Final object reference: cannot point to a new object,
        // but the object's own mutable fields CAN still change.
        final Car reserved = c1;
        reserved.brand = "Tata Nexon EV"; // Allowed
        // reserved = c2;                 // COMPILE ERROR
        System.out.println("Reserved car brand updated to: " + reserved.brand);
        System.out.println("Warranty: " + warrantyYears + " years");

        // Using a final class (usable as an object, just not inheritable)
        EngineCode ec = new EngineCode("ENG-2026-X");
        ec.printCode();
    }
}

/*
 * ============================================================
 * EXPECTED OUTPUT
 * ============================================================
 * [Main static block] Runs before main()
 * --- Program starts ---
 * [Static block 1] Class loaded. Showroom set to Pune
 * [Static block 2] Highway limit: 120 km/h
 * Showroom: Pune | Total cars created: 0
 * Showroom: Pune | Total cars created: 3
 * Showroom: Mumbai | Total cars created: 3
 * Tata Nexon (CH-101): Brakes & airbags OK.
 * MG ZS EV (CH-103): Brakes & airbags OK.
 * MG ZS EV: Tyre pressure OK.
 * Reserved car brand updated to: Tata Nexon EV
 * Warranty: 3 years
 * Locked Engine Code: ENG-2026-X
 */